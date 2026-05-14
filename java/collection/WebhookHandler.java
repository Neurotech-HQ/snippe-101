import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class WebhookHandler {

    private static final String WEBHOOK_SECRET = "your_webhook_secret_here";

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(3000), 0);
        server.createContext("/webhooks/snippe", WebhookHandler::handleWebhook);
        server.start();
        System.out.println("Webhook server running on port 3000");
    }

    private static void handleWebhook(HttpExchange exchange) throws IOException {
        if (!"POST".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        byte[] payload = exchange.getRequestBody().readAllBytes();
        String signature = exchange.getRequestHeaders().getFirst("X-Webhook-Signature");

        if (signature == null || !verifySignature(payload, signature)) {
            System.out.println("Invalid webhook signature");
            sendResponse(exchange, 401, "{\"error\": \"Invalid signature\"}");
            return;
        }

        String body = new String(payload, StandardCharsets.UTF_8);
        String eventType = exchange.getRequestHeaders().getFirst("X-Webhook-Event");

        System.out.println("Event: " + eventType);

        switch (eventType != null ? eventType : "") {
            case "payment.completed" -> {
                System.out.println("Payment completed!");
                // Parse JSON body to get amount, settlement, customer details
                // Mark order as paid, deliver product/service
            }
            case "payment.failed" -> {
                System.out.println("Payment failed!");
                // Notify customer, offer retry
            }
            case "payout.completed" -> {
                System.out.println("Payout completed!");
                // Update records, notify sender
            }
            case "payout.failed" -> {
                System.out.println("Payout failed!");
                // Funds returned to balance, notify sender
            }
            default -> System.out.println("Unhandled event type: " + eventType);
        }

        // Always respond 200 within 30 seconds
        sendResponse(exchange, 200, "{\"received\": true}");
    }

    private static boolean verifySignature(byte[] payload, String signature) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(WEBHOOK_SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hash = mac.doFinal(payload);
            String expected = bytesToHex(hash);
            return MessageDigest.isEqual(expected.getBytes(), signature.getBytes());
        } catch (Exception e) {
            return false;
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private static void sendResponse(HttpExchange exchange, int statusCode, String body) throws IOException {
        byte[] responseBytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, responseBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBytes);
        }
    }
}

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DynamicQR {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";

        String body = """
                {
                    "payment_type": "dynamic-qr",
                    "details": {
                        "amount": 500,
                        "currency": "TZS",
                        "redirect_url": "https://your_domain.com/payment_done",
                        "cancel_url": "https://your_domain.com/payment_failed"
                    },
                    "phone_number": "255781000000",
                    "customer": {
                        "firstname": "John",
                        "lastname": "Doe",
                        "email": "john@example.com"
                    },
                    "webhook_url": "https://yoursite.com/webhooks/snippe",
                    "metadata": {
                        "order_id": "ORD-12345"
                    }
                }
                """;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "qr-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Use data.payment_qr_code to render a QR code for the customer to scan
        // Or redirect to data.payment_url as an alternative
    }
}

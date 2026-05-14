import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ErrorHandling {

    private static final String API_KEY = "snp_your_api_key_here";
    private static final HttpClient client = HttpClient.newHttpClient();

    public static String createPayment(String paymentJson) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments"))
                .header("Authorization", "Bearer " + API_KEY)
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "pay-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(paymentJson))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String body = response.body();

        // Simple check: if response contains "error" status, handle it
        if (body.contains("\"status\":\"error\"") || body.contains("\"status\": \"error\"")) {
            int statusCode = response.statusCode();

            switch (statusCode) {
                case 400 -> System.out.println("Validation error — fix request data and retry");
                case 401 -> System.out.println("Invalid API key — check your API key");
                case 403 -> System.out.println("Missing scope — create new API key with required scope");
                case 422 -> System.out.println("Idempotency key conflict — use a new key");
                case 429 -> {
                    String retryAfter = response.headers().firstValue("X-Ratelimit-Reset").orElse("60");
                    System.out.println("Rate limited. Retry after " + retryAfter + "s");
                    // Wait and retry with exponential backoff
                }
                case 500 -> System.out.println("Server error — retry with exponential backoff");
                case 503 -> System.out.println("Service temporarily unavailable — retry later");
                default -> System.out.println("Unexpected error: " + statusCode);
            }

            System.out.println("Response: " + body);
            return null;
        }

        return body;
    }

    public static void main(String[] args) throws Exception {
        String paymentJson = """
                {
                    "payment_type": "mobile",
                    "details": {
                        "amount": 1000,
                        "currency": "TZS"
                    },
                    "phone_number": "255781000000",
                    "customer": {
                        "firstname": "John",
                        "lastname": "Doe",
                        "email": "john@example.com"
                    }
                }
                """;

        String result = createPayment(paymentJson);
        if (result != null) {
            System.out.println("Payment created: " + result);
        } else {
            System.out.println("Payment failed — check errors above");
        }
    }
}

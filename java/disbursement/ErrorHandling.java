import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ErrorHandling {

    private static final String API_KEY = "snp_your_api_key_here";
    private static final HttpClient client = HttpClient.newHttpClient();

    public static String createPayout(String payoutJson) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payouts/send"))
                .header("Authorization", "Bearer " + API_KEY)
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "payout-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(payoutJson))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String body = response.body();

        if (body.contains("\"status\":\"error\"") || body.contains("\"status\": \"error\"")) {
            int statusCode = response.statusCode();

            switch (statusCode) {
                case 400 -> System.out.println("Validation error — fix request data and retry");
                case 401 -> System.out.println("Invalid API key — check your API key");
                case 403 -> System.out.println("Missing scope — create new API key with disbursement:create scope");
                case 422 -> System.out.println("Idempotency key conflict — use a new key");
                case 429 -> {
                    String retryAfter = response.headers().firstValue("X-Ratelimit-Reset").orElse("60");
                    System.out.println("Rate limited. Retry after " + retryAfter + "s");
                }
                case 500 -> {
                    System.out.println("Server error — could be insufficient balance");
                    // e.g. "insufficient balance: available 5000, required 6500"
                }
                case 503 -> System.out.println("Service temporarily unavailable — retry later");
                default -> System.out.println("Unexpected error: " + statusCode);
            }

            System.out.println("Response: " + body);
            return null;
        }

        return body;
    }

    public static void main(String[] args) throws Exception {
        String payoutJson = """
                {
                    "amount": 5000,
                    "channel": "mobile",
                    "recipient_phone": "255781000000",
                    "recipient_name": "John Doe",
                    "narration": "Salary payment"
                }
                """;

        String result = createPayout(payoutJson);
        if (result != null) {
            System.out.println("Payout created: " + result);
        } else {
            System.out.println("Payout failed — check errors above");
        }
    }
}

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MobileMoneyPayout {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";

        String body = """
                {
                    "amount": 5000,
                    "channel": "mobile",
                    "recipient_phone": "255781000000",
                    "recipient_name": "John Doe",
                    "narration": "Salary payment January 2026",
                    "webhook_url": "https://yoursite.com/webhooks/snippe",
                    "metadata": {
                        "employee_id": "EMP-001",
                        "payroll_id": "PAY-2026-01"
                    }
                }
                """;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payouts/send"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "payout-mobile-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // data.reference — unique payout reference
        // data.status    — "pending" initially
        // data.fees      — transaction fees
        // data.total     — total deducted (amount + fees)
    }
}

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BankTransferPayout {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";

        String body = """
                {
                    "amount": 5000,
                    "channel": "bank",
                    "recipient_bank": "ABSA",
                    "recipient_account": "0200000000",
                    "recipient_name": "John Doe",
                    "narration": "Invoice payment INV-2026-001",
                    "webhook_url": "https://yoursite.com/webhooks/snippe",
                    "metadata": {
                        "invoice_id": "INV-2026-001"
                    }
                }
                """;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payouts/send"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "payout-bank-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Supported banks: CRDB, NMB, NBC, ABSA, KCB, EQUITY, DTB, STANBIC, and 30+ more
        // See docs for full list of bank codes
    }
}

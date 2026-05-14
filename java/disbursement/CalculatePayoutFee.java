import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CalculatePayoutFee {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";
        int amount = 5000;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payouts/fee?amount=" + amount))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // data.amount       — payout amount
        // data.fee_amount   — fee charged
        // data.total_amount — total deducted (amount + fee)
        // data.currency     — currency code
    }
}

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GetPayoutStatus {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";
        String payoutReference = "667c9279-846f-4001-b046-fdecab204f4f";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payouts/" + payoutReference))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Possible statuses: pending, completed, failed, reversed
    }
}

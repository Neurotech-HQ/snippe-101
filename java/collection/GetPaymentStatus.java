import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GetPaymentStatus {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";
        String paymentReference = "6a490816-799b-4fc9-b9b6-2ec67c54e17e";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments/" + paymentReference))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Possible statuses: pending, completed, failed, voided, expired
    }
}

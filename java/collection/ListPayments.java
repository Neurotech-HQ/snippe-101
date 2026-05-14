import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ListPayments {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments?limit=20&offset=0"))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // data.items  — list of payments
        // data.total  — total number of payments
        // data.limit  — results per page
        // data.offset — current offset
    }
}

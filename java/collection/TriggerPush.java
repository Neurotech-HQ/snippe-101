import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TriggerPush {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";
        String paymentReference = "6a490816-799b-4fc9-b9b6-2ec67c54e17e";

        HttpClient client = HttpClient.newHttpClient();

        // Retry push to the original phone number
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments/" + paymentReference + "/push"))
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Or send push to a different phone number
        String altBody = """
                {
                    "phone": "+255787654321"
                }
                """;

        HttpRequest altRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.snippe.sh/v1/payments/" + paymentReference + "/push"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(altBody))
                .build();

        HttpResponse<String> altResponse = client.send(altRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println(altResponse.body());
    }
}

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CardPayment {
    public static void main(String[] args) throws Exception {
        String apiKey = "snp_your_api_key_here";

        String body = """
                {
                    "payment_type": "card",
                    "details": {
                        "amount": 1000,
                        "currency": "TZS",
                        "redirect_url": "https://your_domain.com/payment_done",
                        "cancel_url": "https://your_domain.com/payment_failed"
                    },
                    "phone_number": "255781000000",
                    "customer": {
                        "firstname": "John",
                        "lastname": "Doe",
                        "email": "john@example.com",
                        "address": "123 Main St",
                        "city": "Dar es Salaam",
                        "state": "DSM",
                        "postcode": "14101",
                        "country": "TZ"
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
                .header("Idempotency-Key", "card-" + System.currentTimeMillis() / 1000)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        // Redirect the customer to data.payment_url to complete card payment
    }
}

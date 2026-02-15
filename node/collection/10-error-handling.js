const API_KEY = "snp_your_api_key_here";

async function createPayment(paymentData) {
  const response = await fetch("https://api.snippe.sh/v1/payments", {
    method: "POST",
    headers: {
      Authorization: `Bearer ${API_KEY}`,
      "Content-Type": "application/json",
      "Idempotency-Key": `pay-${Date.now()}`,
    },
    body: JSON.stringify(paymentData),
  });

  const data = await response.json();

  if (data.status === "error") {
    switch (data.code) {
      case 400:
        console.log(`Validation error: ${data.message}`);
        // Fix request data and retry
        break;

      case 401:
        console.log("Invalid API key");
        // Check your API key
        break;

      case 403:
        console.log(`Missing scope: ${data.message}`);
        // Create new API key with required scope
        break;

      case 404:
        console.log("Resource not found");
        break;

      case 422:
        console.log("Idempotency key conflict — use a new key");
        break;

      case 429:
        const retryAfter = response.headers.get("X-Ratelimit-Reset");
        console.log(`Rate limited. Retry after ${retryAfter}s`);
        // Wait and retry with exponential backoff
        break;

      case 500:
        console.log(`Server error: ${data.message}`);
        // Retry with exponential backoff
        break;

      case 503:
        console.log("Service temporarily unavailable — retry later");
        break;

      default:
        console.log(`Unexpected error: ${data.code} ${data.message}`);
    }
    return null;
  }

  return data.data;
}

// Example: create a mobile money payment with error handling
const result = await createPayment({
  payment_type: "mobile",
  details: { amount: 1000, currency: "TZS" },
  phone_number: "255781000000",
  customer: {
    firstname: "John",
    lastname: "Doe",
    email: "john@example.com",
  },
});

if (result) {
  console.log("Payment created:", result.reference);
} else {
  console.log("Payment failed — check errors above");
}

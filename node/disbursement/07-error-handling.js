const API_KEY = "snp_your_api_key_here";

async function createPayout(payoutData) {
  const response = await fetch("https://api.snippe.sh/v1/payouts/send", {
    method: "POST",
    headers: {
      Authorization: `Bearer ${API_KEY}`,
      "Content-Type": "application/json",
      "Idempotency-Key": `payout-${Date.now()}`,
    },
    body: JSON.stringify(payoutData),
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
        // Create new API key with disbursement:create scope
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
        // Could be insufficient balance
        console.log(`Server error: ${data.message}`);
        // e.g. "insufficient balance: available 5000, required 6500"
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

// Example: create a mobile money payout with error handling
const result = await createPayout({
  amount: 5000,
  channel: "mobile",
  recipient_phone: "255781000000",
  recipient_name: "John Doe",
  narration: "Salary payment",
});

if (result) {
  console.log("Payout created:", result.reference);
  console.log("Fees:", result.fees.value, result.fees.currency);
  console.log("Total deducted:", result.total.value, result.total.currency);
} else {
  console.log("Payout failed — check errors above");
}

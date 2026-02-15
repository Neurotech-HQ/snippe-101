const API_KEY = "snp_your_api_key_here";

const response = await fetch("https://api.snippe.sh/v1/payments", {
  method: "POST",
  headers: {
    Authorization: `Bearer ${API_KEY}`,
    "Content-Type": "application/json",
    "Idempotency-Key": `mobile-${Date.now()}`,
  },
  body: JSON.stringify({
    payment_type: "mobile",
    details: {
      amount: 1000,
      currency: "TZS",
    },
    phone_number: "255781000000",
    customer: {
      firstname: "John",
      lastname: "Doe",
      email: "john@example.com",
    },
    webhook_url: "https://yoursite.com/webhooks/snippe",
    metadata: {
      order_id: "ORD-12345",
    },
  }),
});

const data = await response.json();
console.log(data);

// Customer will receive a USSD push on their phone to authorize the payment

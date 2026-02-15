const API_KEY = "snp_your_api_key_here";

const response = await fetch("https://api.snippe.sh/v1/payments", {
  method: "POST",
  headers: {
    Authorization: `Bearer ${API_KEY}`,
    "Content-Type": "application/json",
    "Idempotency-Key": `card-${Date.now()}`,
  },
  body: JSON.stringify({
    payment_type: "card",
    details: {
      amount: 1000,
      currency: "TZS",
      redirect_url: "https://your_domain.com/payment_done",
      cancel_url: "https://your_domain.com/payment_failed",
    },
    phone_number: "255781000000",
    customer: {
      firstname: "John",
      lastname: "Doe",
      email: "john@example.com",
      address: "123 Main St",
      city: "Dar es Salaam",
      state: "DSM",
      postcode: "14101",
      country: "TZ",
    },
    webhook_url: "https://yoursite.com/webhooks/snippe",
    metadata: {
      order_id: "ORD-12345",
    },
  }),
});

const data = await response.json();
console.log(data);

// Redirect the customer to data.data.payment_url to complete card payment

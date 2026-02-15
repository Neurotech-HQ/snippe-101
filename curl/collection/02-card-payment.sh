curl -X POST https://api.snippe.sh/v1/payments \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: card-$(date +%s)" \
  -d '{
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
  }'

# Redirect the customer to the payment_url in the response to complete card payment

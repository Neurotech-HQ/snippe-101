curl -X POST https://api.snippe.sh/v1/payments \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: mobile-$(date +%s)" \
  -d '{
    "payment_type": "mobile",
    "details": {
      "amount": 1000,
      "currency": "TZS"
    },
    "phone_number": "255781000000",
    "customer": {
      "firstname": "John",
      "lastname": "Doe",
      "email": "john@example.com"
    },
    "webhook_url": "https://yoursite.com/webhooks/snippe",
    "metadata": {
      "order_id": "ORD-12345"
    }
  }'

# Customer will receive a USSD push on their phone to authorize the payment

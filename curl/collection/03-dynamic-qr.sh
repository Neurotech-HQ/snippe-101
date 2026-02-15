curl -X POST https://api.snippe.sh/v1/payments \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: qr-$(date +%s)" \
  -d '{
    "payment_type": "dynamic-qr",
    "details": {
      "amount": 500,
      "currency": "TZS",
      "redirect_url": "https://your_domain.com/payment_done",
      "cancel_url": "https://your_domain.com/payment_failed"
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

# Use the payment_qr_code from the response to render a QR code for the customer
# Or redirect to payment_url as an alternative

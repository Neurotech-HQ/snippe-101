curl -X POST https://api.snippe.sh/v1/payouts/send \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: payout-mobile-$(date +%s)" \
  -d '{
    "amount": 5000,
    "channel": "mobile",
    "recipient_phone": "255781000000",
    "recipient_name": "John Doe",
    "narration": "Salary payment January 2026",
    "webhook_url": "https://yoursite.com/webhooks/snippe",
    "metadata": {
      "employee_id": "EMP-001",
      "payroll_id": "PAY-2026-01"
    }
  }'

# Supported networks: Airtel Money, Mixx by Yas (Tigo), HaloPesa
# Phone format: 255XXXXXXXXX

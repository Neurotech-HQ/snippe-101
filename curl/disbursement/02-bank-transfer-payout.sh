curl -X POST https://api.snippe.sh/v1/payouts/send \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: payout-bank-$(date +%s)" \
  -d '{
    "amount": 5000,
    "channel": "bank",
    "recipient_bank": "ABSA",
    "recipient_account": "0200000000",
    "recipient_name": "John Doe",
    "narration": "Invoice payment INV-2026-001",
    "webhook_url": "https://yoursite.com/webhooks/snippe",
    "metadata": {
      "invoice_id": "INV-2026-001"
    }
  }'

# Supported banks: CRDB, NMB, NBC, ABSA, KCB, EQUITY, DTB, STANBIC, and 30+ more
# See docs for full list of bank codes

import requests
import time

API_KEY = "snp_your_api_key_here"

response = requests.post(
    "https://api.snippe.sh/v1/payouts/send",
    headers={
        "Authorization": f"Bearer {API_KEY}",
        "Content-Type": "application/json",
        "Idempotency-Key": f"payout-bank-{int(time.time())}",
    },
    json={
        "amount": 5000,
        "channel": "bank",
        "recipient_bank": "ABSA",
        "recipient_account": "0200000000",
        "recipient_name": "John Doe",
        "narration": "Invoice payment INV-2026-001",
        "webhook_url": "https://yoursite.com/webhooks/snippe",
        "metadata": {
            "invoice_id": "INV-2026-001",
        },
    },
)

data = response.json()
print(data)

# Supported banks: CRDB, NMB, NBC, ABSA, KCB, EQUITY, DTB, STANBIC, and 30+ more
# See docs for full list of bank codes

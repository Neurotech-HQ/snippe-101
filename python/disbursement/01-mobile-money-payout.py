import requests
import time

API_KEY = "snp_your_api_key_here"

response = requests.post(
    "https://api.snippe.sh/v1/payouts/send",
    headers={
        "Authorization": f"Bearer {API_KEY}",
        "Content-Type": "application/json",
        "Idempotency-Key": f"payout-mobile-{int(time.time())}",
    },
    json={
        "amount": 5000,
        "channel": "mobile",
        "recipient_phone": "255781000000",
        "recipient_name": "John Doe",
        "narration": "Salary payment January 2026",
        "webhook_url": "https://yoursite.com/webhooks/snippe",
        "metadata": {
            "employee_id": "EMP-001",
            "payroll_id": "PAY-2026-01",
        },
    },
)

data = response.json()
print(data)

# data["data"]["reference"] — unique payout reference
# data["data"]["status"]    — "pending" initially
# data["data"]["fees"]      — transaction fees
# data["data"]["total"]     — total deducted (amount + fees)

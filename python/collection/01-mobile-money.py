import requests
import time

API_KEY = "snp_your_api_key_here"

response = requests.post(
    "https://api.snippe.sh/v1/payments",
    headers={
        "Authorization": f"Bearer {API_KEY}",
        "Content-Type": "application/json",
        "Idempotency-Key": f"mobile-{int(time.time())}",
    },
    json={
        "payment_type": "mobile",
        "details": {
            "amount": 1000,
            "currency": "TZS",
        },
        "phone_number": "255781000000",
        "customer": {
            "firstname": "John",
            "lastname": "Doe",
            "email": "john@example.com",
        },
        "webhook_url": "https://yoursite.com/webhooks/snippe",
        "metadata": {
            "order_id": "ORD-12345",
        },
    },
)

data = response.json()
print(data)

# Customer will receive a USSD push on their phone to authorize the payment

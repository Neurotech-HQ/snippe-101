import requests
import time

API_KEY = "snp_your_api_key_here"

response = requests.post(
    "https://api.snippe.sh/v1/payments",
    headers={
        "Authorization": f"Bearer {API_KEY}",
        "Content-Type": "application/json",
        "Idempotency-Key": f"qr-{int(time.time())}",
    },
    json={
        "payment_type": "dynamic-qr",
        "details": {
            "amount": 500,
            "currency": "TZS",
            "redirect_url": "https://your_domain.com/payment_done",
            "cancel_url": "https://your_domain.com/payment_failed",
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

# Use data["data"]["payment_qr_code"] to render a QR code for the customer to scan
# Or redirect to data["data"]["payment_url"] as an alternative

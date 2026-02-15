import time
import requests

API_KEY = "snp_your_api_key_here"


def create_payment(payment_data):
    response = requests.post(
        "https://api.snippe.sh/v1/payments",
        headers={
            "Authorization": f"Bearer {API_KEY}",
            "Content-Type": "application/json",
            "Idempotency-Key": f"pay-{int(time.time())}",
        },
        json=payment_data,
    )

    data = response.json()

    if data["status"] == "error":
        code = data["code"]
        message = data.get("message", "Unknown error")

        if code == 400:
            print(f"Validation error: {message}")
            # Fix request data and retry

        elif code == 401:
            print("Invalid API key")
            # Check your API key

        elif code == 403:
            print(f"Missing scope: {message}")
            # Create new API key with required scope

        elif code == 422:
            print("Idempotency key conflict — use a new key")

        elif code == 429:
            retry_after = response.headers.get("X-Ratelimit-Reset", "60")
            print(f"Rate limited. Retry after {retry_after}s")
            # Wait and retry with exponential backoff

        elif code == 500:
            print(f"Server error: {message}")
            # Retry with exponential backoff

        elif code == 503:
            print("Service temporarily unavailable — retry later")

        else:
            print(f"Unexpected error: {code} {message}")

        return None

    return data["data"]


# Example: create a mobile money payment with error handling
result = create_payment({
    "payment_type": "mobile",
    "details": {"amount": 1000, "currency": "TZS"},
    "phone_number": "255781000000",
    "customer": {
        "firstname": "John",
        "lastname": "Doe",
        "email": "john@example.com",
    },
})

if result:
    print(f"Payment created: {result['reference']}")
else:
    print("Payment failed — check errors above")

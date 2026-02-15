import time
import requests

API_KEY = "snp_your_api_key_here"


def create_payout(payout_data):
    response = requests.post(
        "https://api.snippe.sh/v1/payouts/send",
        headers={
            "Authorization": f"Bearer {API_KEY}",
            "Content-Type": "application/json",
            "Idempotency-Key": f"payout-{int(time.time())}",
        },
        json=payout_data,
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
            # Create new API key with disbursement:create scope

        elif code == 422:
            print("Idempotency key conflict — use a new key")

        elif code == 429:
            retry_after = response.headers.get("X-Ratelimit-Reset", "60")
            print(f"Rate limited. Retry after {retry_after}s")
            # Wait and retry with exponential backoff

        elif code == 500:
            # Could be insufficient balance
            print(f"Server error: {message}")
            # e.g. "insufficient balance: available 5000, required 6500"

        elif code == 503:
            print("Service temporarily unavailable — retry later")

        else:
            print(f"Unexpected error: {code} {message}")

        return None

    return data["data"]


# Example: create a mobile money payout with error handling
result = create_payout({
    "amount": 5000,
    "channel": "mobile",
    "recipient_phone": "255781000000",
    "recipient_name": "John Doe",
    "narration": "Salary payment",
})

if result:
    print(f"Payout created: {result['reference']}")
    print(f"Fees: {result['fees']['value']} {result['fees']['currency']}")
    print(f"Total deducted: {result['total']['value']} {result['total']['currency']}")
else:
    print("Payout failed — check errors above")

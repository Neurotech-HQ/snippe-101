import hmac
import hashlib

from flask import Flask, request, jsonify

app = Flask(__name__)
WEBHOOK_SECRET = "your_webhook_secret_here"


def verify_signature(payload, signature):
    expected = hmac.new(
        WEBHOOK_SECRET.encode(),
        payload,
        hashlib.sha256,
    ).hexdigest()
    return hmac.compare_digest(signature, expected)


@app.route("/webhooks/snippe", methods=["POST"])
def webhook():
    # Verify webhook signature
    signature = request.headers.get("X-Webhook-Signature", "")
    if not verify_signature(request.get_data(), signature):
        print("Invalid webhook signature")
        return jsonify({"error": "Invalid signature"}), 401

    event = request.get_json()
    event_type = request.headers.get("X-Webhook-Event")  # e.g. "payment.completed"

    print(f"Event: {event_type}")
    print(f"Reference: {event['data']['reference']}")

    if event_type == "payment.completed":
        data = event["data"]
        print(f"Payment completed: {data['amount']['value']} {data['amount']['currency']}")
        print(f"Net settlement: {data['settlement']['net']['value']}")
        print(f"Customer: {data['customer']['phone']}")
        # Mark order as paid, deliver product/service

    elif event_type == "payment.failed":
        print(f"Payment failed: {event['data'].get('failure_reason')}")
        # Notify customer, offer retry

    elif event_type == "payout.completed":
        data = event["data"]
        print(f"Payout completed: {data['amount']['value']} {data['amount']['currency']}")
        # Update records, notify sender

    elif event_type == "payout.failed":
        print(f"Payout failed: {event['data'].get('failure_reason')}")
        # Funds returned to balance, notify sender

    else:
        print(f"Unhandled event type: {event_type}")

    # Always respond 200 within 30 seconds
    return jsonify({"received": True}), 200


if __name__ == "__main__":
    app.run(port=3000, debug=True)

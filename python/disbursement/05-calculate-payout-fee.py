import requests

API_KEY = "snp_your_api_key_here"
AMOUNT = 5000

response = requests.get(
    "https://api.snippe.sh/v1/payouts/fee",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
    params={
        "amount": AMOUNT,
    },
)

data = response.json()
print(data)

# data["data"]["amount"]       — payout amount
# data["data"]["fee_amount"]   — fee charged
# data["data"]["total_amount"] — total deducted (amount + fee)
# data["data"]["currency"]     — currency code

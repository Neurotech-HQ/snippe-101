import requests

API_KEY = "snp_your_api_key_here"
PAYOUT_REFERENCE = "667c9279-846f-4001-b046-fdecab204f4f"

response = requests.get(
    f"https://api.snippe.sh/v1/payouts/{PAYOUT_REFERENCE}",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
)

data = response.json()
print(data)

# Possible statuses: pending, completed, failed, reversed

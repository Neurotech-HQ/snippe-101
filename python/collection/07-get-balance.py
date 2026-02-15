import requests

API_KEY = "snp_your_api_key_here"

response = requests.get(
    "https://api.snippe.sh/v1/payments/balance",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
)

data = response.json()
print(data)

# data["data"]["balance"]   — total balance
# data["data"]["available"] — available balance (ready to withdraw)

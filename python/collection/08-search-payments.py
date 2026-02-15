import requests

API_KEY = "snp_your_api_key_here"
PAYMENT_REFERENCE = "6a490816-799b-4fc9-b9b6-2ec67c54e17e"

response = requests.get(
    "https://api.snippe.sh/v1/payments/search",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
    params={
        "reference": PAYMENT_REFERENCE,
    },
)

data = response.json()
print(data)

import requests

API_KEY = "snp_your_api_key_here"
PAYMENT_REFERENCE = "6a490816-799b-4fc9-b9b6-2ec67c54e17e"

# Retry push to the original phone number
response = requests.post(
    f"https://api.snippe.sh/v1/payments/{PAYMENT_REFERENCE}/push",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
)

data = response.json()
print(data)

# Or send push to a different phone number
response_alt = requests.post(
    f"https://api.snippe.sh/v1/payments/{PAYMENT_REFERENCE}/push",
    headers={
        "Authorization": f"Bearer {API_KEY}",
        "Content-Type": "application/json",
    },
    json={
        "phone": "+255787654321",
    },
)

data_alt = response_alt.json()
print(data_alt)

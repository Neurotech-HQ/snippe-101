import requests

API_KEY = "snp_your_api_key_here"

response = requests.get(
    "https://api.snippe.sh/v1/payouts",
    headers={
        "Authorization": f"Bearer {API_KEY}",
    },
    params={
        "limit": 20,
        "offset": 0,
    },
)

data = response.json()
print(data)

# data["data"]["items"]  — list of payouts
# data["data"]["total"]  — total number of payouts
# data["data"]["limit"]  — results per page (max 100)
# data["data"]["offset"] — current offset

curl -X GET "https://api.snippe.sh/v1/payouts?limit=20&offset=0" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Response includes:
# data.items  — array of payouts
# data.total  — total number of payouts
# data.limit  — results per page (max 100)
# data.offset — current offset

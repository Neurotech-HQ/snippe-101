curl -X GET "https://api.snippe.sh/v1/payments?limit=20&offset=0" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Response includes:
# data.items  — array of payments
# data.total  — total number of payments
# data.limit  — results per page
# data.offset — current offset

curl -X GET https://api.snippe.sh/v1/payments/balance \
  -H "Authorization: Bearer snp_your_api_key_here"

# Response includes:
# data.balance   — total balance
# data.available — available balance (ready to withdraw)

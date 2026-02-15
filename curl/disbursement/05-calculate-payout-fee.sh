curl -X GET "https://api.snippe.sh/v1/payouts/fee?amount=5000" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Response includes:
# data.amount       — payout amount
# data.fee_amount   — fee charged
# data.total_amount — total deducted (amount + fee)
# data.currency     — currency code

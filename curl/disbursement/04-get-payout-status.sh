PAYOUT_REFERENCE="667c9279-846f-4001-b046-fdecab204f4f"

curl -X GET "https://api.snippe.sh/v1/payouts/${PAYOUT_REFERENCE}" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Possible statuses: pending, completed, failed, reversed

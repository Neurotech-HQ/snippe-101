PAYMENT_REFERENCE="6a490816-799b-4fc9-b9b6-2ec67c54e17e"

curl -X GET "https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Possible statuses: pending, completed, failed, voided, expired

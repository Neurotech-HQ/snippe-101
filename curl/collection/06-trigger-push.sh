PAYMENT_REFERENCE="6a490816-799b-4fc9-b9b6-2ec67c54e17e"

# Retry push to the original phone number
curl -X POST "https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}/push" \
  -H "Authorization: Bearer snp_your_api_key_here"

# Or send push to a different phone number
curl -X POST "https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}/push" \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -d '{"phone": "+255787654321"}'

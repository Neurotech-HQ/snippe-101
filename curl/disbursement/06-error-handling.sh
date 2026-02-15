# Example: create a payout and check for errors
# The -w flag prints the HTTP status code, -s silences progress

RESPONSE=$(curl -s -w "\n%{http_code}" -X POST https://api.snippe.sh/v1/payouts/send \
  -H "Authorization: Bearer snp_your_api_key_here" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: payout-$(date +%s)" \
  -d '{
    "amount": 5000,
    "channel": "mobile",
    "recipient_phone": "255781000000",
    "recipient_name": "John Doe",
    "narration": "Salary payment"
  }')

# Split response body and HTTP status code
BODY=$(echo "$RESPONSE" | head -n -1)
HTTP_CODE=$(echo "$RESPONSE" | tail -n 1)

echo "HTTP Status: $HTTP_CODE"
echo "Response: $BODY"

# Handle by status code
case $HTTP_CODE in
  200|201) echo "Success!" ;;
  400)     echo "Validation error — check request data" ;;
  401)     echo "Invalid API key" ;;
  403)     echo "Missing scope — need disbursement:create" ;;
  404)     echo "Resource not found" ;;
  422)     echo "Idempotency key conflict — use a new key" ;;
  429)     echo "Rate limited — wait and retry" ;;
  500)     echo "Server error — could be insufficient balance" ;;
  503)     echo "Service unavailable — retry later" ;;
  *)       echo "Unexpected status: $HTTP_CODE" ;;
esac

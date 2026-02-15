const API_KEY = "snp_your_api_key_here";
const PAYMENT_REFERENCE = "6a490816-799b-4fc9-b9b6-2ec67c54e17e";

const response = await fetch(
  `https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}`,
  {
    headers: {
      Authorization: `Bearer ${API_KEY}`,
    },
  }
);

const data = await response.json();
console.log(data);

// Possible statuses: pending, completed, failed, voided, expired

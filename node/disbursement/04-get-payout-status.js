const API_KEY = "snp_your_api_key_here";
const PAYOUT_REFERENCE = "667c9279-846f-4001-b046-fdecab204f4f";

const response = await fetch(
  `https://api.snippe.sh/v1/payouts/${PAYOUT_REFERENCE}`,
  {
    headers: {
      Authorization: `Bearer ${API_KEY}`,
    },
  }
);

const data = await response.json();
console.log(data);

// Possible statuses: pending, completed, failed, reversed

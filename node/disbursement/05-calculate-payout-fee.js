const API_KEY = "snp_your_api_key_here";
const AMOUNT = 5000;

const response = await fetch(
  `https://api.snippe.sh/v1/payouts/fee?amount=${AMOUNT}`,
  {
    headers: {
      Authorization: `Bearer ${API_KEY}`,
    },
  }
);

const data = await response.json();
console.log(data);

// data.data.amount       — payout amount
// data.data.fee_amount   — fee charged
// data.data.total_amount — total deducted (amount + fee)
// data.data.currency     — currency code

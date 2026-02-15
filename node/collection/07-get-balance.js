const API_KEY = "snp_your_api_key_here";

const response = await fetch("https://api.snippe.sh/v1/payments/balance", {
  headers: {
    Authorization: `Bearer ${API_KEY}`,
  },
});

const data = await response.json();
console.log(data);

// data.data.balance   — total balance
// data.data.available — available balance (ready to withdraw)

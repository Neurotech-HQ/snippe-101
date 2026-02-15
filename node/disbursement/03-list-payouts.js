const API_KEY = "snp_your_api_key_here";

const response = await fetch(
  "https://api.snippe.sh/v1/payouts?limit=20&offset=0",
  {
    headers: {
      Authorization: `Bearer ${API_KEY}`,
    },
  }
);

const data = await response.json();
console.log(data);

// data.data.items  — array of payouts
// data.data.total  — total number of payouts
// data.data.limit  — results per page (max 100)
// data.data.offset — current offset

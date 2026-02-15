const API_KEY = "snp_your_api_key_here";
const PAYMENT_REFERENCE = "6a490816-799b-4fc9-b9b6-2ec67c54e17e";

// Retry push to the original phone number
const response = await fetch(
  `https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}/push`,
  {
    method: "POST",
    headers: {
      Authorization: `Bearer ${API_KEY}`,
    },
  }
);

const data = await response.json();
console.log(data);

// Or send push to a different phone number
const responseAlt = await fetch(
  `https://api.snippe.sh/v1/payments/${PAYMENT_REFERENCE}/push`,
  {
    method: "POST",
    headers: {
      Authorization: `Bearer ${API_KEY}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      phone: "+255787654321",
    }),
  }
);

const dataAlt = await responseAlt.json();
console.log(dataAlt);

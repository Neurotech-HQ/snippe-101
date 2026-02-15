const API_KEY = "snp_your_api_key_here";

const response = await fetch("https://api.snippe.sh/v1/payouts/send", {
  method: "POST",
  headers: {
    Authorization: `Bearer ${API_KEY}`,
    "Content-Type": "application/json",
    "Idempotency-Key": `payout-bank-${Date.now()}`,
  },
  body: JSON.stringify({
    amount: 5000,
    channel: "bank",
    recipient_bank: "ABSA",
    recipient_account: "0200000000",
    recipient_name: "John Doe",
    narration: "Invoice payment INV-2026-001",
    webhook_url: "https://yoursite.com/webhooks/snippe",
    metadata: {
      invoice_id: "INV-2026-001",
    },
  }),
});

const data = await response.json();
console.log(data);

// Supported banks: CRDB, NMB, NBC, ABSA, KCB, EQUITY, DTB, STANBIC, and 30+ more
// See docs for full list of bank codes

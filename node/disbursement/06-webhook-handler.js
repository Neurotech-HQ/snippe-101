import crypto from "crypto";
import express from "express";

const app = express();
const WEBHOOK_SECRET = "your_webhook_secret_here";

// Parse raw body for signature verification
app.use(express.json({ verify: (req, _res, buf) => (req.rawBody = buf) }));

function verifySignature(rawBody, signature) {
  const expected = crypto
    .createHmac("sha256", WEBHOOK_SECRET)
    .update(rawBody)
    .digest("hex");
  return crypto.timingSafeEqual(Buffer.from(signature), Buffer.from(expected));
}

app.post("/webhooks/snippe", (req, res) => {
  // Verify webhook signature
  const signature = req.headers["x-webhook-signature"];
  if (!verifySignature(req.rawBody, signature)) {
    console.log("Invalid webhook signature");
    return res.status(401).json({ error: "Invalid signature" });
  }

  const event = req.body;
  const eventType = req.headers["x-webhook-event"]; // e.g. "payment.completed"

  console.log(`Event: ${eventType}`);
  console.log(`Reference: ${event.data.reference}`);

  switch (eventType) {
    case "payment.completed":
      console.log(
        `Payment completed: ${event.data.amount.value} ${event.data.amount.currency}`,
      );
      console.log(`Net settlement: ${event.data.settlement.net.value}`);
      console.log(`Customer: ${event.data.customer.phone}`);
      // Mark order as paid, deliver product/service
      break;

    case "payment.failed":
      console.log(`Payment failed: ${event.data.failure_reason}`);
      // Notify customer, offer retry
      break;

    case "payout.completed":
      console.log(
        `Payout completed: ${event.data.amount.value} ${event.data.amount.currency}`,
      );
      // Update records, notify sender
      break;

    case "payout.failed":
      console.log(`Payout failed: ${event.data.failure_reason}`);
      // Funds returned to balance, notify sender
      break;

    default:
      console.log(`Unhandled event type: ${eventType}`);
  }

  // Always respond 200 within 30 seconds
  res.status(200).json({ received: true });
});

app.listen(3000, () => {
  console.log("Webhook server running on http://localhost:3000");
});

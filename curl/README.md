# Snippe 101 -- cURL

All examples are shell scripts you can run from any terminal. No dependencies needed.

## Requirements

- cURL (pre-installed on macOS and most Linux distros)
- A terminal

## How to Run

Every file is standalone. Just run it directly:

```bash
bash collection/01-mobile-money.sh
```

Or make it executable first:

```bash
chmod +x collection/01-mobile-money.sh
./collection/01-mobile-money.sh
```

Replace `snp_your_api_key_here` with your actual API key before running.

## Collection (Accepting Payments)

Follow the files in order for the full payment flow:

| File | What You'll Learn |
|------|-------------------|
| `collection/01-mobile-money.sh` | Create a payment that sends a USSD push to the customer's phone. They confirm on their device, you get paid. Supports Airtel Money, M-Pesa, Mixx by Yas, and Halotel. |
| `collection/02-card-payment.sh` | Create a payment that returns a `payment_url`. Redirect your customer there to enter their card details. Requires full billing info (address, city, country). After payment, customer is sent to your `redirect_url` or `cancel_url`. |
| `collection/03-dynamic-qr.sh` | Create a payment that returns a `payment_qr_code` string. Render it as a QR image in your app. Customer scans it with their mobile money app to pay. Great for in-store or POS. |
| `collection/04-list-payments.sh` | Fetch all your payments with pagination. Use `limit` and `offset` query params to page through results. Returns amount, status, customer info, and settlement details for each payment. |
| `collection/05-get-payment-status.sh` | Check a single payment by its reference. Use this to verify payment status after a webhook or to poll for completion. Statuses: `pending`, `completed`, `failed`, `voided`, `expired`. |
| `collection/06-trigger-push.sh` | Retry the USSD push for a pending payment. Useful when the customer missed the first push or it timed out. You can also send the push to a different phone number. |
| `collection/07-get-balance.sh` | Check your Snippe account balance. Shows both total balance and available balance (what you can withdraw or use for payouts). |
| `collection/08-search-payments.sh` | Search for a specific payment by its reference. Useful when you need to look up a transaction from your order system. |
| `collection/09-error-handling.sh` | Makes a payment request and parses the HTTP status code to handle every error type (400, 401, 403, 404, 422, 429, 500, 503). |

> **Note:** cURL doesn't have a webhook handler since webhooks require a running server. See the [Node.js](../node) or [Python](../python) examples for webhook handling.

## Disbursement (Sending Money)

| File | What You'll Learn |
|------|-------------------|
| `disbursement/01-mobile-money-payout.sh` | Send money to a mobile money account. Specify amount, recipient phone number, and name. Supports Airtel, Tigo (Mixx by Yas), and HaloPesa. Response shows fees and total deducted. |
| `disbursement/02-bank-transfer-payout.sh` | Send money to a bank account. Requires bank code (e.g. `CRDB`, `NMB`, `ABSA`), account number, and recipient name. Supports 40+ Tanzanian banks. |
| `disbursement/03-list-payouts.sh` | Fetch all your payouts with pagination. Same `limit`/`offset` pattern as listing payments. Returns recipient info, fees, and status for each payout. |
| `disbursement/04-get-payout-status.sh` | Check a single payout by its reference. Statuses: `pending`, `completed`, `failed`, `reversed`. |
| `disbursement/05-calculate-payout-fee.sh` | Calculate the fee for a payout amount before sending it. Use this to check you have enough balance. Returns `amount`, `fee_amount`, and `total_amount`. |
| `disbursement/06-error-handling.sh` | Makes a payout request and parses the HTTP status code to handle every error type. Includes the common `insufficient balance` scenario. |

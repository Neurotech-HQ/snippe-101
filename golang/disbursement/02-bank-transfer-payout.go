package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"time"
)

const apiKey = "snp_your_api_key_here"

func main() {
	body, _ := json.Marshal(map[string]interface{}{
		"amount":            5000,
		"channel":           "bank",
		"recipient_bank":    "ABSA",
		"recipient_account": "0200000000",
		"recipient_name":    "John Doe",
		"narration":         "Invoice payment INV-2026-001",
		"webhook_url":       "https://yoursite.com/webhooks/snippe",
		"metadata": map[string]string{
			"invoice_id": "INV-2026-001",
		},
	})

	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payouts/send", bytes.NewReader(body))
	req.Header.Set("Authorization", "Bearer "+apiKey)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", fmt.Sprintf("payout-bank-%d", time.Now().UnixMilli()))

	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		fmt.Println("Request failed:", err)
		return
	}
	defer resp.Body.Close()

	var data map[string]interface{}
	json.NewDecoder(resp.Body).Decode(&data)
	out, _ := json.MarshalIndent(data, "", "  ")
	fmt.Println(string(out))

	// Supported banks: CRDB, NMB, NBC, ABSA, KCB, EQUITY, DTB, STANBIC, and 30+ more
	// See docs for full list of bank codes
}

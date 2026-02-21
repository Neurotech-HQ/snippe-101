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
		"amount":          5000,
		"channel":         "mobile",
		"recipient_phone": "255781000000",
		"recipient_name":  "John Doe",
		"narration":       "Salary payment January 2026",
		"webhook_url":     "https://yoursite.com/webhooks/snippe",
		"metadata": map[string]string{
			"employee_id": "EMP-001",
			"payroll_id":  "PAY-2026-01",
		},
	})

	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payouts/send", bytes.NewReader(body))
	req.Header.Set("Authorization", "Bearer "+apiKey)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", fmt.Sprintf("payout-mobile-%d", time.Now().UnixMilli()))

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

	// data["data"]["reference"] — unique payout reference
	// data["data"]["status"]    — "pending" initially
	// data["data"]["fees"]      — transaction fees
	// data["data"]["total"]     — total deducted (amount + fees)
}

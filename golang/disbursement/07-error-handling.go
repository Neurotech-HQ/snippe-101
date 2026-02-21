package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"time"
)

const apiKey = "snp_your_api_key_here"

func createPayout(payoutData map[string]interface{}) map[string]interface{} {
	body, _ := json.Marshal(payoutData)

	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payouts/send", bytes.NewReader(body))
	req.Header.Set("Authorization", "Bearer "+apiKey)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", fmt.Sprintf("payout-%d", time.Now().UnixMilli()))

	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		fmt.Println("Request failed:", err)
		return nil
	}
	defer resp.Body.Close()

	var data map[string]interface{}
	json.NewDecoder(resp.Body).Decode(&data)

	if data["status"] == "error" {
		code := data["code"].(float64)
		message := data["message"]

		switch int(code) {
		case 400:
			fmt.Printf("Validation error: %v\n", message)
			// Fix request data and retry

		case 401:
			fmt.Println("Invalid API key")
			// Check your API key

		case 403:
			fmt.Printf("Missing scope: %v\n", message)
			// Create new API key with disbursement:create scope

		case 422:
			fmt.Println("Idempotency key conflict — use a new key")

		case 429:
			retryAfter := resp.Header.Get("X-Ratelimit-Reset")
			fmt.Printf("Rate limited. Retry after %ss\n", retryAfter)
			// Wait and retry with exponential backoff

		case 500:
			// Could be insufficient balance
			fmt.Printf("Server error: %v\n", message)
			// e.g. "insufficient balance: available 5000, required 6500"

		case 503:
			fmt.Println("Service temporarily unavailable — retry later")

		default:
			fmt.Printf("Unexpected error: %v %v\n", code, message)
		}
		return nil
	}

	return data["data"].(map[string]interface{})
}

func main() {
	// Example: create a mobile money payout with error handling
	result := createPayout(map[string]interface{}{
		"amount":          5000,
		"channel":         "mobile",
		"recipient_phone": "255781000000",
		"recipient_name":  "John Doe",
		"narration":       "Salary payment",
	})

	if result != nil {
		fmt.Println("Payout created:", result["reference"])
		fees := result["fees"].(map[string]interface{})
		total := result["total"].(map[string]interface{})
		fmt.Printf("Fees: %v %v\n", fees["value"], fees["currency"])
		fmt.Printf("Total deducted: %v %v\n", total["value"], total["currency"])
	} else {
		fmt.Println("Payout failed — check errors above")
	}
}

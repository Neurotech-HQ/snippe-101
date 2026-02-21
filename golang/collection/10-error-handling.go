package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"time"
)

const apiKey = "snp_your_api_key_here"

func createPayment(paymentData map[string]interface{}) map[string]interface{} {
	body, _ := json.Marshal(paymentData)

	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payments", bytes.NewReader(body))
	req.Header.Set("Authorization", "Bearer "+apiKey)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", fmt.Sprintf("pay-%d", time.Now().UnixMilli()))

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
			// Create new API key with required scope

		case 404:
			fmt.Println("Resource not found")

		case 422:
			fmt.Println("Idempotency key conflict — use a new key")

		case 429:
			retryAfter := resp.Header.Get("X-Ratelimit-Reset")
			fmt.Printf("Rate limited. Retry after %ss\n", retryAfter)
			// Wait and retry with exponential backoff

		case 500:
			fmt.Printf("Server error: %v\n", message)
			// Retry with exponential backoff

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
	// Example: create a mobile money payment with error handling
	result := createPayment(map[string]interface{}{
		"payment_type": "mobile",
		"details": map[string]interface{}{
			"amount":   1000,
			"currency": "TZS",
		},
		"phone_number": "255781000000",
		"customer": map[string]string{
			"firstname": "John",
			"lastname":  "Doe",
			"email":     "john@example.com",
		},
	})

	if result != nil {
		fmt.Println("Payment created:", result["reference"])
	} else {
		fmt.Println("Payment failed — check errors above")
	}
}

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
		"webhook_url": "https://yoursite.com/webhooks/snippe",
		"metadata": map[string]string{
			"order_id": "ORD-12345",
		},
	})

	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payments", bytes.NewReader(body))
	req.Header.Set("Authorization", "Bearer "+apiKey)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", fmt.Sprintf("mobile-%d", time.Now().UnixMilli()))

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

	// Customer will receive a USSD push on their phone to authorize the payment
}

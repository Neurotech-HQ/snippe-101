package main

import (
	"crypto/hmac"
	"crypto/sha256"
	"encoding/hex"
	"encoding/json"
	"fmt"
	"io"
	"log"
	"net/http"
)

const webhookSecret = "your_webhook_secret_here"

func verifySignature(body []byte, signature string) bool {
	mac := hmac.New(sha256.New, []byte(webhookSecret))
	mac.Write(body)
	expected := hex.EncodeToString(mac.Sum(nil))
	return hmac.Equal([]byte(signature), []byte(expected))
}

func webhookHandler(w http.ResponseWriter, r *http.Request) {
	body, err := io.ReadAll(r.Body)
	if err != nil {
		http.Error(w, "Failed to read body", http.StatusBadRequest)
		return
	}
	defer r.Body.Close()

	// Verify webhook signature
	signature := r.Header.Get("X-Webhook-Signature")
	if !verifySignature(body, signature) {
		fmt.Println("Invalid webhook signature")
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusUnauthorized)
		json.NewEncoder(w).Encode(map[string]string{"error": "Invalid signature"})
		return
	}

	var event map[string]interface{}
	json.Unmarshal(body, &event)

	eventType := r.Header.Get("X-Webhook-Event") // e.g. "payment.completed"
	data := event["data"].(map[string]interface{})

	fmt.Printf("Event: %s\n", eventType)
	fmt.Printf("Reference: %s\n", data["reference"])

	switch eventType {
	case "payment.completed":
		amount := data["amount"].(map[string]interface{})
		settlement := data["settlement"].(map[string]interface{})
		net := settlement["net"].(map[string]interface{})
		customer := data["customer"].(map[string]interface{})
		fmt.Printf("Payment completed: %v %v\n", amount["value"], amount["currency"])
		fmt.Printf("Net settlement: %v\n", net["value"])
		fmt.Printf("Customer: %v\n", customer["phone"])
		// Mark order as paid, deliver product/service

	case "payment.failed":
		fmt.Printf("Payment failed: %v\n", data["failure_reason"])
		// Notify customer, offer retry

	case "payout.completed":
		amount := data["amount"].(map[string]interface{})
		fmt.Printf("Payout completed: %v %v\n", amount["value"], amount["currency"])
		// Update records, notify sender

	case "payout.failed":
		fmt.Printf("Payout failed: %v\n", data["failure_reason"])
		// Funds returned to balance, notify sender

	default:
		fmt.Printf("Unhandled event type: %s\n", eventType)
	}

	// Always respond 200 within 30 seconds
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(map[string]bool{"received": true})
}

func main() {
	http.HandleFunc("/webhooks/snippe", webhookHandler)
	fmt.Println("Webhook server running on http://localhost:3000")
	log.Fatal(http.ListenAndServe(":3000", nil))
}

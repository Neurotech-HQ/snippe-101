package main

import (
	"encoding/json"
	"fmt"
	"net/http"
)

const apiKey = "snp_your_api_key_here"
const amount = 5000

func main() {
	req, _ := http.NewRequest("GET", fmt.Sprintf("https://api.snippe.sh/v1/payouts/fee?amount=%d", amount), nil)
	req.Header.Set("Authorization", "Bearer "+apiKey)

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

	// data["data"]["amount"]       — payout amount
	// data["data"]["fee_amount"]   — fee charged
	// data["data"]["total_amount"] — total deducted (amount + fee)
	// data["data"]["currency"]     — currency code
}

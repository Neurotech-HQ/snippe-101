package main

import (
	"encoding/json"
	"fmt"
	"net/http"
)

const apiKey = "snp_your_api_key_here"
const paymentReference = "6a490816-799b-4fc9-b9b6-2ec67c54e17e"

func main() {
	req, _ := http.NewRequest("GET", "https://api.snippe.sh/v1/payments/"+paymentReference, nil)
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

	// Possible statuses: pending, completed, failed, voided, expired
}

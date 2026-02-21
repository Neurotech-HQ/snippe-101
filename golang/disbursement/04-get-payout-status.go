package main

import (
	"encoding/json"
	"fmt"
	"net/http"
)

const apiKey = "snp_your_api_key_here"
const payoutReference = "667c9279-846f-4001-b046-fdecab204f4f"

func main() {
	req, _ := http.NewRequest("GET", "https://api.snippe.sh/v1/payouts/"+payoutReference, nil)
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

	// Possible statuses: pending, completed, failed, reversed
}

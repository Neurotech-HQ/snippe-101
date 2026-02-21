package main

import (
	"encoding/json"
	"fmt"
	"net/http"
)

const apiKey = "snp_your_api_key_here"

func main() {
	req, _ := http.NewRequest("GET", "https://api.snippe.sh/v1/payouts?limit=20&offset=0", nil)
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

	// data["data"]["items"]  — array of payouts
	// data["data"]["total"]  — total number of payouts
	// data["data"]["limit"]  — results per page (max 100)
	// data["data"]["offset"] — current offset
}

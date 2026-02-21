package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
)

const apiKey = "snp_your_api_key_here"
const paymentReference = "6a490816-799b-4fc9-b9b6-2ec67c54e17e"

func main() {
	// Retry push to the original phone number
	req, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payments/"+paymentReference+"/push", nil)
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

	// Or send push to a different phone number
	altBody, _ := json.Marshal(map[string]string{
		"phone": "+255787654321",
	})

	reqAlt, _ := http.NewRequest("POST", "https://api.snippe.sh/v1/payments/"+paymentReference+"/push", bytes.NewReader(altBody))
	reqAlt.Header.Set("Authorization", "Bearer "+apiKey)
	reqAlt.Header.Set("Content-Type", "application/json")

	respAlt, err := http.DefaultClient.Do(reqAlt)
	if err != nil {
		fmt.Println("Request failed:", err)
		return
	}
	defer respAlt.Body.Close()

	var dataAlt map[string]interface{}
	json.NewDecoder(respAlt.Body).Decode(&dataAlt)
	outAlt, _ := json.MarshalIndent(dataAlt, "", "  ")
	fmt.Println(string(outAlt))
}

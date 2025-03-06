package com.printbind.whatsapp;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class WhatsAppService {

    // WhatsApp Cloud API Credentials (Replace with your actual values)
    private static final String ACCESS_TOKEN = "YOUR_ACCESS_TOKEN";
    private static final String PHONE_NUMBER_ID = "YOUR_PHONE_NUMBER_ID";
    private static final String API_URL = "https://graph.facebook.com/v17.0/" + PHONE_NUMBER_ID + "/messages";

    public String sendMessage(String recipientPhone, String messageText) {
        try {
            // Prepare request headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(ACCESS_TOKEN);

            // Prepare message payload
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("messaging_product", "whatsapp");
            requestBody.put("to", recipientPhone);
            requestBody.put("type", "text");

            Map<String, String> textContent = new HashMap<>();
            textContent.put("body", messageText);
            requestBody.put("text", textContent);

            // Make HTTP request
            RestTemplate restTemplate = new RestTemplate();
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(API_URL, HttpMethod.POST, request, String.class);

            return response.getBody();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}

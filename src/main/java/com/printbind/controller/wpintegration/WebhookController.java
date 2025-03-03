package com.printbind.controller.wpintegration;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @PostMapping("/whatsapp")
    public ResponseEntity<String> receiveMessage(@RequestParam Map<String, String> params) {
        String from = params.get("From");
        String body = params.get("Body");

        System.out.println("Received message from " + from + ": " + body);
        return ResponseEntity.ok("Message received");
    }
}

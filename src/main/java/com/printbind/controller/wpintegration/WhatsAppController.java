package com.printbind.controller.wpintegration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/whatsapp")
public class WhatsAppController {

    @Autowired
    private WhatsAppService whatsAppService;

    @PostMapping("/send")
    public ResponseEntity<String> sendWhatsAppMessage(@RequestBody SendMessageRequest request) {
        String messageId = whatsAppService.sendMessage(request.getTo(), request.getMessage());
        return ResponseEntity.ok("Message sent successfully. ID: " + messageId);
    }
}

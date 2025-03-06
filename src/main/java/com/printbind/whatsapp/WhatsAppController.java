package com.printbind.whatsapp;

import com.printbind.controller.BaseController;
import com.printbind.model.response.GlobalResponse;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/whatsapp")
public class WhatsAppController extends BaseController {

    private final WhatsAppService whatsAppService;

    public WhatsAppController(WhatsAppService whatsAppService) {
        this.whatsAppService = whatsAppService;
    }

    @GetMapping("/send")
    public ResponseEntity<GlobalResponse> sendWhatsAppMessage(
            @RequestParam String phone,
            @RequestParam String message
    ) {
        return ok(whatsAppService.sendMessage(phone, message), GlobalConstant.MSG_SENT_SUCCESS);
    }
}

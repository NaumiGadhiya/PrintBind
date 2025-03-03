package com.printbind.controller.wpintegration;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppService {

    @Autowired
    private TwilioConfig twilioConfig;

    public String sendMessage(String to, String message) {
        Message msg = Message.creator(
                new PhoneNumber("whatsapp:" + to),
                new PhoneNumber(twilioConfig.getPhoneNumber()),
                message
        ).create();

        return msg.getSid();
    }
}
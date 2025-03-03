package com.printbind.controller.wpintegration;

import lombok.Data;

@Data
public class SendMessageRequest {
    private String to;
    private String message;
}

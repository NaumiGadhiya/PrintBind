package com.printbind.payload;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class NotificationPayload {

  
    @NotEmpty(message = "title is required")
    private String title;

    @NotEmpty(message = "subtitle is required")
    private String subtitle;

    private byte[] image;
}

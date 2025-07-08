package com.printbind.model.response;

import com.printbind.model.Notification.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationResponse {
    private Long id;
    private String title;
    private String subtitle;
    private byte[] image;
    private LocalDateTime date;
    private Status status;
}

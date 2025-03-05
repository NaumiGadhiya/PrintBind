package com.printbind.service;

import com.printbind.model.Notification;
import com.printbind.payload.NotificationPayload;

import java.util.List;

public interface NotificationService {
    Notification create(NotificationPayload payload);
    List<Notification> getAll();
    void delete(Long id);
}

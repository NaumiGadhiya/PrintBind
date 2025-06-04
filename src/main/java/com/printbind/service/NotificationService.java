package com.printbind.service;

import com.printbind.model.response.NotificationResponse;
import com.printbind.payload.NotificationPayload;

import java.util.List;

public interface NotificationService {
    NotificationResponse create(NotificationPayload payload);
    List<NotificationResponse> getAll();
    void delete(Long id);
}

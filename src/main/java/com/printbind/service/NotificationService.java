package com.printbind.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.printbind.model.response.NotificationResponse;
import com.printbind.payload.NotificationPayload;

import java.util.List;

public interface NotificationService {
    NotificationResponse create(NotificationPayload payload) throws FirebaseMessagingException;
    List<NotificationResponse> getAll();
    void delete(Long id);
}

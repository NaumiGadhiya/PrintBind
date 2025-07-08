
package com.printbind.service.impl;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.printbind.model.Notification;
import com.printbind.model.response.NotificationResponse;
import com.printbind.payload.NotificationPayload;
import com.printbind.repository.NotificationRepository;
import com.printbind.repository.UserDeviceTokenRepository;
import com.printbind.service.NotificationService;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserDeviceTokenRepository userDeviceTokenRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository,
                                   UserDeviceTokenRepository userDeviceTokenRepository) {
        this.notificationRepository = notificationRepository;
        this.userDeviceTokenRepository = userDeviceTokenRepository;
    }

    @Override
    public NotificationResponse create(NotificationPayload payload) {
        boolean hasRecipients =
                userDeviceTokenRepository.countTokensOfNonAdminUsers() > 0;

        if (!hasRecipients) {
            return null;
        }

        Notification noti = new Notification();
        noti.setImage(payload.getImage());
        noti.setTitle(payload.getTitle());
        noti.setSubtitle(payload.getSubtitle());
        noti.setStatus(Notification.Status.HOT);
        noti.setDate(LocalDateTime.now());

        Notification saved = notificationRepository.save(noti);

        // send FCM after saving
        List<String> allTokens = userDeviceTokenRepository.findTokensOfNonAdminUsers();

        for (String token : allTokens) {
            sendPushFCM(token, saved.getTitle(), saved.getSubtitle());
        }

        return mapToResponse(saved);
    }

    public void sendPushFCM(String deviceToken, String title, String body) {
        try {
            Message message = Message.builder()
                    .setToken(deviceToken)
                    .setNotification(com.google.firebase.messaging.Notification.builder()
                            .setTitle(title)
                            .setBody(body)
                            .build())
                    .build();

            String response = FirebaseMessaging.getInstance().send(message);
            System.out.println("Sent message: " + response);
        } catch (FirebaseMessagingException e) {
            e.printStackTrace();
        }
    }


    @Override
    public List<NotificationResponse> getAll() {
        return notificationRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found");
        }
        notificationRepository.deleteById(id);
    }


      // 0 - second, 0 minute, 0 hour, * (everyday of month), * (every month of year),  ? (any day of wek)
     // @Scheduled(cron = "0 0 0/6 * * ?") // Runs every 6 hours
    // 
    //  "0 0 12 * * ?"	//EVRYDAY NOON 12
    // "0 0 6 * * ?"	//every day 6am
    // "0 0 0 ? * MON"	everymonday midnight
    // "0 */10 * * * ?") // Every 10minute
    // @Scheduled(cron = "0 * * * * ?")//every minute
    @Scheduled(cron = "0 0 0 * * ?") // Runs daily at midnight
    @Transactional
    public void updateNotificationStatus() {
        System.out.println("Notification schedule called");
        List<Notification> notifications = notificationRepository.findAll();
        LocalDateTime now = LocalDateTime.now();

        for (Notification noti : notifications) {
            if (noti.getDate() != null) {
                long daysOld = java.time.Duration.between(noti.getDate(), now).toDays();

                if (daysOld > 30) {
                    notificationRepository.delete(noti); // Delete notifications older than 30 days
                } else if (daysOld > 7) {
                    noti.setStatus(Notification.Status.NEW); // Set NEW status for notifications older than 7 days
                }
            }
        }

        notifications = notificationRepository.findAll();

        notificationRepository.saveAll(notifications); // Save updated statuses
    }

    private NotificationResponse mapToResponse(Notification noti) {
        NotificationResponse response = new NotificationResponse();
        response.setId(noti.getId());
        response.setTitle(noti.getTitle());
        response.setSubtitle(noti.getSubtitle());
        response.setDate(noti.getDate());
        response.setStatus(noti.getStatus());
        response.setImage(noti.getImage());
        return response;
    }
}

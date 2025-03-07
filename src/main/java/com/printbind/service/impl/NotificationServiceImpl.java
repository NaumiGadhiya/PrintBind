
package com.printbind.service.impl;

import com.printbind.model.Notification;
import com.printbind.payload.NotificationPayload;
import com.printbind.repository.NotificationRepository;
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

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public Notification create(NotificationPayload payload) {
        Notification noti = new Notification();
        noti.setImage(payload.getImage());
        noti.setTitle(payload.getTitle());
        noti.setSubtitle(payload.getSubtitle());
        noti.setStatus(Notification.Status.HOT);
        noti.setDate(LocalDateTime.now());

        return notificationRepository.save(noti);
    }

    @Override
    public List<Notification> getAll() {
        return notificationRepository.findAll();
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
    //whnever this runs it shows error but code works unsusre why error is coming
    public void updateNotificationStatus() {
        System.out.println("schedule called");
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
        notificationRepository.saveAll(notifications); // Save updated statuses
    }
}

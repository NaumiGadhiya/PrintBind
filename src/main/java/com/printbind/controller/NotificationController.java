package com.printbind.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.printbind.model.response.GlobalResponse;
import com.printbind.model.response.NotificationResponse;
import com.printbind.payload.NotificationPayload;
import com.printbind.service.NotificationService;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController extends BaseController {


    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    //    @GetMapping
//    public ResponseEntity<GlobalResponse> getAll(
//            @RequestParam(required = false) Notification.Status status) {
//
//        List<NotificationResponse> list = (status == null)
//                ? notificationService.getAll()
//                : notificationService.getByStatus(status);
//
//        return ok(list, GlobalConstant.RETRIEVE_SUCCESS_MSG);
//    }
// 
// Get api to get Notification
// status are NEW,HOT,NONE ( enum )
// in UI when status is NONE than don't show anything in UI status, other wise show new or hot
//     
    @GetMapping("")
    public ResponseEntity<GlobalResponse> getAll() {
        List<NotificationResponse> responses = notificationService.getAll();
        return ok(responses, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    @PostMapping(value = "", consumes = {"multipart/form-data"})
    public ResponseEntity<GlobalResponse> create(
            @RequestParam("title") String title,
            @RequestParam(value = "subtitle", required = false) String subtitle,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException, FirebaseMessagingException {

        NotificationPayload payload = new NotificationPayload();
        payload.setImage(image.getBytes());
        payload.setTitle(title);
        payload.setSubtitle(subtitle);

        NotificationResponse notification = notificationService.create(payload);
        if (notification == null) {
            return ok(null, "No eligible user Found");  // or 204 No Content
        }
        return ok(notification, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GlobalResponse> delete(@PathVariable Long id) {
        notificationService.delete(id);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }
}

package com.printbind.controller.wpintegration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping
    public List<Map<String, Object>> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<Map<String, Object>> userList = new ArrayList<>();

        for (User user : users) {
            Map<String, Object> userData = new HashMap<>();
            userData.put("name", user.getName());
            userData.put("phoneNumber", user.getPhoneNumber());
            userData.put("profileImage", user.getProfileImage());

            Optional<Message> lastMessage = messageRepository.findTopByUserOrderByTimestampDesc(user);
            lastMessage.ifPresent(message -> {
                userData.put("lastMessage", message.getMessageText());
                userData.put("lastMessageTime", message.getTimestamp());
            });

            userList.add(userData);
        }
        return userList;
    }
}

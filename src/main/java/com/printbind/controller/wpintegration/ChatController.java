package com.printbind.controller.wpintegration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chats")
public class ChatController {

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping("/{userId}")
    public List<Message> getChatHistory(@PathVariable Long userId) {
        return messageRepository.findByUserIdOrderByTimestampAsc(userId);
    }
}


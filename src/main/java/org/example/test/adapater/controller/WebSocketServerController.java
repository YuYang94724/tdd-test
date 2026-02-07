package org.example.test.adapater.controller;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebSocketServerController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketServerController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping("/server/send")
    public String broadcast(@RequestBody String message) {
        // 廣播給所有訂閱 /topic/all 的 Client
        messagingTemplate.convertAndSend("/topic/all", "Server Broadcast: " + message);
        return "Message sent!";
    }
}
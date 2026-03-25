package com.chatBot.assignment.controller;

import com.chatBot.assignment.dto.MessageRequest;
import com.chatBot.assignment.dto.MessageResponse;
import com.chatBot.assignment.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
public class WebhookController {
    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);
    @Autowired
    WebhookService service;

    @PostMapping
    public ResponseEntity<MessageResponse> receiveMessage(@RequestBody MessageRequest request) {
        logger.info("Received message from {}: {}", request.getSender(), request.getMessage());
        String replyText = service.response(request);
        return ResponseEntity.ok(new MessageResponse(replyText));
    }
}

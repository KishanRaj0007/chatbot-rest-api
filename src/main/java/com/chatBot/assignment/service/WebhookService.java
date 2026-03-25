package com.chatBot.assignment.service;

import com.chatBot.assignment.controller.WebhookController;
import com.chatBot.assignment.dto.MessageRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WebhookService {
    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    public String response(MessageRequest request){
        String incomingText = request.getMessage() != null ? request.getMessage().trim() : "";
        String replyText;
        if (incomingText.equalsIgnoreCase("Hi")) {
            replyText = "Hello";
        } else if (incomingText.equalsIgnoreCase("Bye")) {
            replyText = "Goodbye";
        } else {
            replyText = "I only understand 'Hi' and 'Bye' right now.";
        }
        logger.info("Sending reply: {}", replyText);
        return replyText;
    }
}

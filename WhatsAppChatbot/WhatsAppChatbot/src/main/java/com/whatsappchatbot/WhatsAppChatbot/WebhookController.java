package com.whatsappchatbot.WhatsAppChatbot;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
public class WebhookController {

    @PostMapping("/webhook")
    public Map<String, String> getReply(@RequestBody Map<String, String> input) {

        String msg = input.get("message");
        System.out.println("Message received: " + msg);

        String response;

        if (msg == null) {
            response = "No message";
        } else if (msg.equalsIgnoreCase("Hi")) {
            response = "Hello";
        } else if (msg.equalsIgnoreCase("Bye")) {
            response = "Goodbye";
        } else {
            response = "Invalid Response";
        }

        Map<String, String> result = new HashMap<>();
        result.put("reply", response);

        return result;
    }
}
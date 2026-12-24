package com.smartshop.supportagent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: harjeevansingh
 */

@RestController
public class AgentController {

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public AgentController(ChatClient.Builder chatClientBuilder,
                           OrderTools orderTools) {
        this.chatClient = chatClientBuilder.build();
        this.orderTools = orderTools;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/api/orders")
    public String orders(@RequestParam String message) {
        return chatClient.prompt()
                .system("You help customers with their orders. Use lookupOrder tool and Never guess")
                .user(message)
                .tools(orderTools)
                .call()
                .content();
    }
}

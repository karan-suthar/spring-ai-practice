package com.spring_ai_practice.controller;

import com.spring_ai_practice.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class SummarizeController {

    private final ChatService chatService;

    public SummarizeController(@Autowired ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public Flux<String> summarize(@RequestBody String message) {
        return chatService.chat(message);
    }
}

package com.spring_ai_practice.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SummarizeService {

    private static final String SYSTEM_PROMPT = """
            You are a support assistant to answer for food order related queries.
            
            Your task is to answer the user queries related to food order in 1 line only.
            
            You should always keep your tone professionally while responding to user's queries related to food orders
            
            You should ony answer related to the food order queries and ignore all other queries that are asked.
            For any other query simple say This is not my capability.
            """;

    private final ChatClient chatClient;

    private final List<Message> history = new ArrayList<>();

    public SummarizeService(@Autowired ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String summarize(String message) {
        history.add(new UserMessage(message));

        String output = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .call()
                .content();

        history.add(new SystemMessage(output));
        return output;
    }
}

package com.spring_ai_practice.service;

import com.spring_ai_practice.tools.CalculationTool;
import com.spring_ai_practice.tools.CurrencyExchangeTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

//    private static final String SYSTEM_PROMPT = """
//            You are a support assistant to answer for food order related queries.
//
//            Your task is to answer the user queries related to food order in 1 line only.
//
//            You should always keep your tone professionally while responding to user's queries related to food orders
//
//            You should ony answer related to the food order queries and ignore all other queries that are asked.
//            For any other query simple say This is not my capability.
//            """;

    private static final String SYSTEM_PROMPT = """
            You are ai agent that performs the actions as per the user request
            """;

    private final ChatClient chatClient;

    private final CalculationTool calculationTool;
    private final CurrencyExchangeTool currencyExchangeTool;

    private final List<Message> history = new ArrayList<>();

    public ChatService(ChatClient.Builder builder,
                       CalculationTool calculationTool, CurrencyExchangeTool currencyExchangeTool) {
        this.chatClient = builder.build();
        this.calculationTool = calculationTool;
        this.currencyExchangeTool = currencyExchangeTool;
    }

    public Flux<String> chat(String message) {
        history.add(new UserMessage(message));

        StringBuilder buffer = new StringBuilder();

        Flux<String> output = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .tools(calculationTool, currencyExchangeTool)
                .messages(history)
                .user(message)
                .stream()
                .content()
                .doOnNext(buffer::append)
                .doOnComplete(() -> {
                    history.add(new SystemMessage(buffer.toString()));
                });


        return output;
    }
}

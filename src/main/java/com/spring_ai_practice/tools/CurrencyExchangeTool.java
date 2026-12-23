package com.spring_ai_practice.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CurrencyExchangeTool {

    private final RestClient restClient;

    public CurrencyExchangeTool(RestClient.Builder restClient) {
        this.restClient = restClient.build();
    }

    @Tool(description = "Get the latest exchange rates between two currencies")
    public String getExchangeRate(
            @ToolParam(description = "Source currency code, for example USD")
            String from,
            @ToolParam(description = "Target currency code, for example INR")
            String to) {
        System.out.printf("CurrencyExchangeTool tool is called: %s %s %s\n", from, to);
        return restClient.get().uri("https://api.frankfurter.dev/v2/rate/{from}/{to}",
                        from.toLowerCase(), to.toLowerCase())
                .retrieve().body(String.class);
    }
}

package com.spring_ai_practice.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculationTool {

    @Tool(description = "Tool to perform the calculations for two numbers")
    public double calculate(
            @ToolParam(description = "Supported operations are add, subtract, multiply, divide")
            String operation,
            @ToolParam(description = "This is the first number")
            double a,
            @ToolParam(description = "This is the second number")
            double b) {

        System.out.printf("calculate tool is called: %s %s %s\n", operation, a, b);
        return switch (operation) {
            case "add" -> a + b;
            case "subtract" -> a - b;
            case "multiply" -> a * b;
            case "divide" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("divisor should not be zero");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Please provide supported operation only");
        };

    }
}

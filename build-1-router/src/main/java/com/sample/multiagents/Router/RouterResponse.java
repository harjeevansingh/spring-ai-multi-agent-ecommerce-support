package com.sample.multiagents.Router;

public record RouterResponse(
        Category category,
        String reason,
        String answer
) {
}

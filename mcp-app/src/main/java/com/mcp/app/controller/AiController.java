package com.mcp.app.controller;

import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final ChatClient chatClient;
    //Creating the external tools configuration for
    private final ToolCallbackProvider toolCallbackProvider;


    public AiController(ChatClient.Builder chatclientBuilder, ToolCallbackProvider toolCallbackProvider){

        this.chatClient =chatclientBuilder.
                defaultAdvisors(new SimpleLoggerAdvisor()).build();
        this.toolCallbackProvider= toolCallbackProvider;
        System.out.println("ToolCallbackProvider = " + toolCallbackProvider);
    }

    @PostMapping("/chat")
    public @Nullable String getAiResult(@RequestParam("query") String query){

       ToolCallback[] callbacks = toolCallbackProvider.getToolCallbacks();

        System.out.println("Total tools: " + callbacks.length);

        for (ToolCallback callback : callbacks) {
            System.out.println(callback.getToolDefinition().name());
        }

        return chatClient.prompt()
                .user(query)
                .tools(toolCallbackProvider)
                .call()
                .content();


    }

}

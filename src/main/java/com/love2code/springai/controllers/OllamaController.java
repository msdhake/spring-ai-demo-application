package com.love2code.springai.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ollama")
public class OllamaController {

    final ChatClient chatClient;
    public OllamaController(OllamaChatModel ollamaModel) {
        chatClient = ChatClient.create(ollamaModel);
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnwser(@PathVariable  String message) {
        String response = chatClient
                .prompt(message)
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}

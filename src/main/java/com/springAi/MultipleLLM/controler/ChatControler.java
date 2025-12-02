package com.springAi.MultipleLLM.controler;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class ChatControler {

    private final ChatClient chatClient;



    public ChatControler(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> sendMessage(@RequestParam("q") String q) {

        var result = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(result);
    }
}

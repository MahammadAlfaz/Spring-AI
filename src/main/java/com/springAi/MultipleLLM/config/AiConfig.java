package com.springAi.MultipleLLM.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;

import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static org.springframework.ai.chat.client.ChatClient.builder;

@Configuration
public class AiConfig {
Logger log = LoggerFactory.getLogger(AiConfig.class);
    @Bean
    public ChatClient chatClient( ChatClient.Builder builder,
            @Qualifier("ollamaChatModel") OllamaChatModel model,
            ChatMemory chatMemory
    ) {

        var memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        var safeguard = new SafeGuardAdvisor(List.of("games"));
        var tokenPrint= new SimpleLoggerAdvisor();
        log.info("Chat memory bean: {}", chatMemory.getClass().getName());
        return builder(model)
                .defaultAdvisors(memoryAdvisor,tokenPrint, safeguard)

                .defaultSystem("""
                You are a helpful medical assistant.
            """)
                .build();
    }

}

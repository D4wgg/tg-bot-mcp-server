package ru.cvrsxd.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {
        // Базовый ChatClient, без регистрации инструментов "по умолчанию".
        // Инструменты подключаем точечно там, где они нужны, через .toolCallbacks(...).
        return ChatClient.builder(chatModel).build();
    }
}


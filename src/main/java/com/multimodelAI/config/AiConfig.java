package com.multimodelAI.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean(name="groqChatClient")
    public ChatClient groqChatClient(OpenAiChatModel groqChatModel) {
        return ChatClient.builder(groqChatModel).build();
    }

    @Bean(name="geminiChatClient")
    public ChatClient geminiChatClient(GoogleGenAiChatModel geminiChatModel) {
        return ChatClient.builder(geminiChatModel).build();
    }

}

package com.multimodelAI.controller;

import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.google.genai.GoogleGenAiChatModel;
//import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiModelController {

    private final ChatClient geminiChatClient;
    private final ChatClient groqChatClient;

    public MultiModelController(@Qualifier("groqChatClient") ChatClient groqChatClient, @Qualifier("geminiChatClient") ChatClient geminiChatClient) {
        this.groqChatClient = groqChatClient;
        this.geminiChatClient = geminiChatClient;
    }

//    without configuration class, we can directly inject the models and create clients here
//    public MultiModelController(OpenAiChatModel groqChatModel, GoogleGenAiChatModel geminiChatModel) {
//        this.groqChatClient = ChatClient.builder(groqChatModel).build();
//        this.geminiChatClient = ChatClient.builder(geminiChatModel).build();
//    }

    @GetMapping("/groq")
    public String getGroqResponse(@RequestParam(value = "q") String prompt) {
        System.out.println("Received prompt for Groq: " + prompt);
        return groqChatClient.prompt(prompt).call().content();
    }

    @GetMapping("/gemini")
    public String getGeminiResponse(@RequestParam(value = "q") String prompt) {
        System.out.println("Received prompt for Gemini: " + prompt);
        return geminiChatClient.prompt(prompt).call().content();
    }

}

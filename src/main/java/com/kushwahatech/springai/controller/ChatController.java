package com.kushwahatech.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

//    private ChatClient chatClient;
    private ChatClient openAiChaClient;
    private ChatClient ollamaChaClient;

    public ChatController(
            @Qualifier("openAiChatClient") ChatClient openAiChaClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChaClient){
        this.openAiChaClient = openAiChaClient;
        this.ollamaChaClient = ollamaChaClient;

    }

//    public ChatController(ChatClient.Builder builder){
//        this.chatClient = builder.build();
//    }
//    public ChatController(OpenAiChatModel openAiChatModel, OllamaChatModel ollamaChatModel){
//        this.openAiChaClient = ChatClient.builder(openAiChatModel).build();
//        this.ollamaChaClient = ChatClient.builder(ollamaChatModel).build();
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q){

//        var resultResponse = chatClient.prompt(q).call().content();
        var resultResponse = ollamaChaClient.prompt(q).call().content();
        return ResponseEntity.ok(resultResponse);
    }
}

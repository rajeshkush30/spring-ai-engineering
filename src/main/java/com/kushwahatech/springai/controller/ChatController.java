package com.kushwahatech.springai.controller;

import com.kushwahatech.springai.entity.Tut;
import com.kushwahatech.springai.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<Tut> chat(@RequestParam(value = "q", required = true) String q){

        return ResponseEntity.ok(chatService.chat6(q));

    }

    @GetMapping("/chatTemplate")
    public ResponseEntity<String> chatTemplate(@RequestParam(value = "q", required = true) String q){

        return ResponseEntity.ok(chatService.chatTemplate(q));

    }
}

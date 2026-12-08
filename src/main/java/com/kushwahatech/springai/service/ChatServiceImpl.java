package com.kushwahatech.springai.service;

import com.kushwahatech.springai.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private final ChatClient ollamaChatClient;
    private final ChatClient openAiChatClient;

    public ChatServiceImpl(
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient,
            @Qualifier("openAiChatClient") ChatClient openAiChatClient
    ){
        this.ollamaChatClient = ollamaChatClient;
        this.openAiChatClient = openAiChatClient;
    }
    @Override
    public String chat(String query) {

        var chatResponse = openAiChatClient
                .prompt(query)
                .call()
                .content();
        return chatResponse;
    }

    //  Pass the prompt object
    public String chat2(String query) {
        String q = "Tell me about Virat Kohli?";

       Prompt prompt = new Prompt(q);
//        call the LLM for response
        var chatResponse = openAiChatClient
                .prompt(prompt)
                .call()
                .content();
        return chatResponse;
    }

//  User prompt and System based prompt
    public String chat3(String query) {
        String prompt = "Tell me about Virat Kohli?";
//        call the LLM for response
        var chatResponse = openAiChatClient
                .prompt()
                .user(prompt)
                .system("As expert in Cricket.")
                .call()
                .content();
        return chatResponse;
    }

    //  Response actual message
    public String chat4(String query) {
        String prompt = "Tell me about Virat Kohli?";
//        call the LLM for response
        var content = openAiChatClient
                .prompt(prompt)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
        return content;
    }

    //  Response with metadata
    public String chat5(String query) {
        String prompt = "Tell me about Virat Kohli?";
//        call the LLM for response
        var chatResponseMetadata = openAiChatClient
                .prompt(prompt)
                .call()
                .chatResponse()
                .getMetadata();
        System.out.println(chatResponseMetadata);
        return chatResponseMetadata.getModel();
    }

    //  Prompting and Parsing Responses in Entities and List
    @Override
    public Tut chat6(String query) {
        String prompt = "Tell me about Virat Kohli?";
//        call the LLM for response
        Tut tutorial = openAiChatClient
                .prompt(query)
                .call()
                .entity(Tut.class);

        return tutorial;
    }
}

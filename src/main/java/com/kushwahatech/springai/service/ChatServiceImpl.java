package com.kushwahatech.springai.service;

import com.kushwahatech.springai.entity.Tut;
import com.openai.models.decisions.DecisionInputMessage;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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

    //  Prompting and Parsing Responses in Entities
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

    //  Prompting and Parsing Responses in Entities and List
    public List<Tut> chat7(String query) {
        String prompt = "Tell me about Virat Kohli?";
//        call the LLM for response
        List<Tut> tutorial = openAiChatClient
                .prompt(query)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {});

        return tutorial;
    }

    //Prompt Defaults
    public String chat8(String q){
        String prompt = "Tell me about Virat Kohli?";
        Prompt prompt1 = new Prompt(q, OpenAiChatOptions.builder()
                .model("gpt-4o-mini")
                .temperature(0.3)
                .maxTokens(1000)
                .build());

        return "";
    }

    //Dynamic Templates, Prompt Templating Dynamic Prompts
    public String chat9(String query){
//        String prompt = "Tell me about Virat Kohli?";
//        Prompt prompt1 = new Prompt(q, OpenAiChatOptions.builder()
//                .model("gpt-4o-mini")
//                .temperature(0.3)
//                .maxTokens(1000)
//                .build());
        Prompt prompt = new Prompt(query);
        //Modify this prompt and extra things to prompt make it more interactive
        String queryStr = "As an expert in coding and programing. Always write program in java. Now reply for this question :"+ query;
        var tutorial = openAiChatClient
                .prompt()
                .user(u->u.text(queryStr).param("query", query))
                .call()
                .content();
        return tutorial;
    }

    public String chatTemplate(String q){
        // First step: Prompt templating
        PromptTemplate strTemplate = PromptTemplate
                .builder()
                .template("What is {techName}? tell me example of {exampleName} ")
                .build();
        // Second step: Render the message
        String renderMessage =strTemplate.render(Map.of(
                "techName","Spring",
                "exampleName","Spring Boot"
        ));
        // third step: create the prompt
        Prompt prompt = new Prompt(renderMessage);
        // step 4: call chatClient
        var content = this.openAiChatClient.prompt(prompt).call().content();
        return content;
    }
    // Roles based prompting for example User, System, Assistant , tools/functions/call
    public String systemPrompt(String q){
        var systemPromptTemp = SystemPromptTemplate.builder()
                .template("you are a helpful coding assistant. you are an expert in coding.")
                .build();
        var renderSystemMessage = systemPromptTemp.createMessage();

        var userPromptTemplate = PromptTemplate.builder()
                .template("What is {techName}? tell me example of {exampleName} ")
                .build();

        var renderUsrPromptMessage =userPromptTemplate.createMessage(Map.of(
                "techName","Spring",
                "exampleName","Spring Boot"
        ));
        Prompt prompt = new Prompt(renderSystemMessage,renderUsrPromptMessage);
        return openAiChatClient.prompt(prompt).call().content();
    }

}

package com.hugosergio.ChatAI.Controller;

import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final OllamaChatModel model;

    public ChatController(OllamaChatModel model) {
        this.model = model;
    }

    @GetMapping("/filmes")
    public String chat(@RequestParam String message) throws Exception {
        String prompt = message + " Retorne a resposta em JSON no formato [{\"titulo\":\"...\",\"ano\":YYYY,\"bilheteria\":X.XX}, ...]                                                                                                                                                          ";
        return model.chat(prompt);
    }
}
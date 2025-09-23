package de.neuefische.todobackend.todo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;

@Service
public class ChatGPTService {

    private final RestClient restClient;

    public ChatGPTService(@Value("${app.openai-api-key}") String openaiApiKey) {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader("Authorization", "Bearer " + openaiApiKey)
                .build();
    }

    @PostMapping
    public String checkSpelling(@RequestBody String text) {

        ChatGPTResponse response = restClient.post()
                .uri("/chat/completions")
                .body(new ChatGPTRequest(
                        """
                             Check a text for any spelling mistakes.
                             If the text does not contain any mistakes,
                             send the same text. If there are mistakes —
                             send only correct form. Text: 
                        """ + text
                ))
                .retrieve()
                .body(ChatGPTResponse.class);

        return response.text();
    }

}

record ChatGPTRequest(
        String model,
        List<ChatGPTRequestMessage> messages
) {
    ChatGPTRequest(String message) {
        this("gpt-5", Collections.singletonList(
                new ChatGPTRequestMessage("user", message)));
    }
}
record ChatGPTRequestMessage(
        String role,
        String content
) {
}

record ChatGPTMessage(
        String role,
        String content
) {
}

record ChatGPTResponse(
        List<ChatGPTChoice> choices
) {
    public String text() {
        return choices.get(0).message().content();
    }
}

record ChatGPTChoice(
        ChatGPTMessage message
) {
}

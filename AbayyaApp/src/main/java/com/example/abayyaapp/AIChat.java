package com.example.abayyaapp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
@Service
public class AIChat {



    private final RestTemplate restTemplate = new RestTemplate();
    private final String apiKey;

    public AIChat(@Value("${openai.api-key}") String apiKey) {
        this.apiKey = apiKey;
    }

    private String askAI(String prompt) {
        String url = "https://api.openai.com/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4o-mini");

        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> userMsg = new HashMap<>();
        userMsg.put("role", "user");
        userMsg.put("content", prompt);
        messages.add(userMsg);

        body.put("messages", messages);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<Map> responseEntity = restTemplate.postForEntity(url, requestEntity, Map.class);

        Map responseBody = responseEntity.getBody();
        if (responseBody == null) {
            return "AI did not return a response.";
        }

        List<Map<String, Object>> choices = (List<Map<String, Object>>) responseBody.get("choices");
        if (choices == null || choices.isEmpty()) {
            return "AI returned no choices.";
        }

        Map<String, Object> firstChoice = choices.get(0);
        Map<String, Object> message = (Map<String, Object>) firstChoice.get("message");
        if (message == null) {
            return "AI returned an empty message.";
        }

        Object content = message.get("content");
        return content != null ? content.toString() : "AI returned no content.";
    }




    public String getFastestHorses(String text){
        String prompt = """
        You are a horse speed expert.
        Give a simple, factual answer about the fastest horses.
        Include names, speeds, and achievements.
        Request: %s
        """.formatted(text);

        return askAI(prompt);
    }



    public String howToTakeCareOfHorse(String text){
        String prompt = """
        You are a horse care specialist.
        Give short, practical tips about caring for a horse.
        Keep it simple and beginner-friendly.
        Request: %s
        """.formatted(text);

        return askAI(prompt);
    }



    public String getHorseBreedInfo(String breed){
        String prompt = """
        You are a horse breed expert.
        Give concise info about the breed: %s.
        Include origin, traits, temperament, uses, and care.
        """.formatted(breed);

        return askAI(prompt);
    }





    public String getInterestingFacts(String text){
        String prompt = """
        Give short, fun, and interesting facts about: %s.
        """.formatted(text);

        return askAI(prompt);
    }


}










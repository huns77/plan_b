package com.choongang.univ.internship.isp.student.service;

import org.springframework.http.HttpHeaders;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.internship.isp.dto.ChatMessage;
import com.choongang.univ.internship.isp.dto.ChatRequest;
import com.fasterxml.jackson.databind.JsonNode;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    @Value("${openai.haemin-api-key:default_api_key}")
    private String apiKey;

    @Value("${openai.haemin-api-url}")
    private String apiUrl;

        @PostConstruct
    public void checkApiKey() {
        System.out.println("OpenAI API Key 확인: " + apiKey);
    }

    private final RestTemplateBuilder restTemplateBuilder;

    public String summarizeInternship(String content){
        String prompt = "다음 실습모집요강을 학생들이 이해하기 쉽게 3줄로 요약해줘:\n\n" + content;

        ChatMessage userMessage = new ChatMessage("user", prompt);
        ChatRequest request = new ChatRequest("gpt-3.5-turbo", List.of(userMessage));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<ChatRequest> httpEntity = new HttpEntity<>(request, headers);

        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<JsonNode> response = restTemplate.postForEntity(apiUrl, httpEntity, JsonNode.class);

        return response.getBody().get("choices").get(0).get("message").get("content").asText();
    }

}

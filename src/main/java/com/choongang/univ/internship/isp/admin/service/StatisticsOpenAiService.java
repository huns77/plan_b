package com.choongang.univ.internship.isp.admin.service;

import com.choongang.univ.internship.isp.dto.ChatMessage;
import com.choongang.univ.internship.isp.dto.ChatRequest;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsOpenAiService {

    @Value("${openai.haemin-api-key:default_api_key}")
    private String apiKey;

    @Value("${openai.haemin-api-url}")
    private String apiUrl;

    private final RestTemplateBuilder restTemplateBuilder;

    @PostConstruct
    public void checkApiKey() {
        System.out.println("OpenAI API Key 확인(통계 요약): " + apiKey);
    }

    /**
     * 통계 JSON 문자열을 받아 요약 텍스트 반환
     */
    public String summarizeStatistics(String jsonContent) {
        String prompt = "다음 통계 데이터를 관리자 보고용으로 10줄로 요약해줘 앞에 숫자는 넣지 말고. 이해하기 쉽게가 중요해. 자세하게 주요 특징을 한글로 설명해줘:\n\n" + jsonContent;

        ChatMessage userMessage = new ChatMessage("user", prompt);
        ChatRequest request = new ChatRequest("gpt-3.5-turbo", List.of(userMessage));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<ChatRequest> httpEntity = new HttpEntity<>(request, headers);

        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<JsonNode> response = restTemplate.postForEntity(apiUrl, httpEntity, JsonNode.class);

        return response.getBody()
                .get("choices")
                .get(0)
                .get("message")
                .get("content")
                .asText();
    }
}

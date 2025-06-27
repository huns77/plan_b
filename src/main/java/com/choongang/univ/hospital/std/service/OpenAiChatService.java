package com.choongang.univ.hospital.std.service;

import com.choongang.univ.config.OpenAiClientConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class OpenAiChatService {

    private final OpenAiClientConfig openAiClientConfig;


    public void sendPromptToOpenAi(String prompt) {
        String apiKey = openAiClientConfig.getApiKey();
        // 예: RestTemplate 또는 OpenAI SDK 초기화 시 apiKey 사용
//        OpenAiClient client = new OpenAiClient(apiKey);
//        client.send(prompt);
    //
    //        OpenAiClient client = OpenAiClient.builder()
    //                .apiKey(openAiClientConfig.getApiKey())
    //                .build();
    }
}

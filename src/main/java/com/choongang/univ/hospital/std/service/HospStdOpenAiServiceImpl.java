package com.choongang.univ.hospital.std.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

// Responses API (low-level text generation) 용 파라미터와 응답 클래스
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.Response;


// 공통 모델 열거형
import com.openai.models.ChatModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospStdOpenAiServiceImpl implements HospStdOpenAiService {

    @Value("${OPENAI_API_JJ_KEY:default_api_key}")
    private String apiKey;

    public String generateText(String prompt) {
        log.info(apiKey);
        OpenAIClient client = OpenAIOkHttpClient.builder()
                .apiKey(apiKey)
                .build();


        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .addUserMessage(prompt)
                .model(ChatModel.O3_MINI)
                .build()
                ;

        ChatCompletion aaa =  client.chat().completions().create(params);

        String answer = aaa.choices().get(0).message().content().orElseThrow();

        System.out.println("answer = " + answer);

        return answer;
    }
}

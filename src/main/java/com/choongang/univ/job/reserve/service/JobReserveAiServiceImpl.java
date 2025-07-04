package com.choongang.univ.job.reserve.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import jakarta.annotation.PostConstruct;

@Service
public class JobReserveAiServiceImpl {

    @Value("${openai.gijeong-api-key}")
    private String apiKey;

    private OpenAIClient openAiClient;

    @PostConstruct
    public void init() {
        this.openAiClient = OpenAIOkHttpClient.builder()
                .apiKey(apiKey)
                .build();
    }

    public String recommendRoomsByDateKeyword(String keyword) {
        if (apiKey == null || apiKey.isBlank()) {
            return "AI 요약 기능이 비활성화 되어있습니다. API Key가 설정되어 있지 않습니다.";
        }

        LocalDate today = LocalDate.now(); // 오늘 날짜 (ex. 2025-07-03)
        int year = today.getYear(); // 올해 (ex. 2025)
        String todayStr = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        String prompt = "올해는 " + year + "년이고, 오늘 날짜는 " + todayStr + "야.\n"
                + "아래 문장에서 오늘 이후의 날짜가 있다면 그 날짜를 yyyy-MM-dd 형식으로 한 줄로 출력해줘.\n"
                +
                "아래 문장에서 오늘 이후의 날짜가 있다면 그 날짜를 yyyy-MM-dd 형식으로 한 줄로 출력해줘.\n" +
                // "날짜가 없다면 '예약 가능한 강의실이 없습니다'라고만 출력해.\n" +
                "날짜가 명확하지 않거나 없더라도, 오늘 이후 가장 빠른 날짜를 골라서 출력해줘.\n"+
                "설명하지 말고, 마침표도 쓰지 말고, 줄바꿈 없이 정확하게 써줘.\n" +
                "사용자가 '몇 월'이라고만 말했을 경우에는 다음 규칙을 따라:\n" +
                "- '이번 달'이면 오늘 이후 가장 빠른 날짜를 골라줘.\n" +
                "- '이전 달'이면 내년 같은 달의 날짜로 추정해줘.\n" +
                "- '이번 달 포함 이후 달'이면 올해 기준으로 처리해줘.\n" +
                "- 숫자로 된 월(예: 3월, 12월)도 동일하게 적용해줘.\n" +
                "문장: " + keyword;

        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model(ChatModel.GPT_3_5_TURBO)
                .addUserMessage(prompt)
                .build();

        ChatCompletion completion = openAiClient.chat().completions().create(params);
        return completion.choices().get(0).message().content().orElse("응답 없음").trim();
    }
}
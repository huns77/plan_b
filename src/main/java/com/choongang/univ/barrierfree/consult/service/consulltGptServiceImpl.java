package com.choongang.univ.barrierfree.consult.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// import com.choongang.univ.barrierfree.consult.dto.ReviewDto;
import com.choongang.univ.barrierfree.consult.mapper.consultSqlMapper;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

// import jakarta.annotation.PostConstruct;

@Service
public class consulltGptServiceImpl {

    @Autowired
    private consultSqlMapper consultSqlMapper;
    @Value("${openai.soi.key}")
    private String openaiApiKey;

    public Map<String, Object> reviewByGpt(int counselorId) {
        Map<String, Object> result = new HashMap<>();

        // 1. API 키 체크: 환경변수 없으면 기본값 DEFAULT_KEY라 요약 불가 처리
        if (openaiApiKey.equals("DEFAULT_KEY")) {
            result.put("summary", "API KEY 없음");
            result.put("reviewList", List.of());
            return result;
        }

        // 2. 상담사 후기 리스트 가져오기 (Map<String,Object> 리스트 형태)
        List<Map<String, Object>> reviewList = consultSqlMapper.findReviewsByCounselor(counselorId);

        // 3. 후기 없으면 바로 리턴
        if (reviewList.isEmpty()) {
            result.put("summary", "후기가 없습니다.");
            result.put("reviewList", reviewList);
            return result;
        }

        // 4. 후기 내용만 뽑아서 문자열 리스트 생성 (Map에서 key "content"로 후기 내용 추출)
        List<String> reviewContents = new ArrayList<>();
        for (Map<String, Object> review : reviewList) {
            String content = (String) review.get("content"); // 여기 key 이름이 'content' 맞는지 확인 필요
            if (content != null && !content.isEmpty()) {
                reviewContents.add(content);
            }
        }

        // 5. GPT에게 줄 prompt 만들기 (후기 목록을 \n- 로 구분해서 문자열화)
        String prompt = """
                다음은 상담사에 대한 후기들이야. 짧게 친절하고 간단하게 요약해줘.
                후기 목록:
                - %s
                """.formatted(String.join("\n- ", reviewContents));

        // 6. OpenAI 클라이언트 생성 (키 포함)
        OpenAIClient client = OpenAIOkHttpClient.builder()
                .apiKey(openaiApiKey)
                .build();

        // 7. ChatCompletion 파라미터 생성 (prompt와 모델 설정)
        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .addUserMessage(prompt)
                .model(ChatModel.O3_MINI)
                .build();

        // 8. OpenAI 호출해서 응답받기
        ChatCompletion response = client.chat().completions().create(params);
        String gptAnswer = response.choices().get(0).message().content().orElse("요약 실패");

        // 9. 결과 반환: 요약 텍스트 + 원본 후기 리스트
        result.put("summary", gptAnswer);
        result.put("reviewList", reviewList);
        // System.out.println("===================");
        // System.out.println("OpenAI API Key: " + openaiApiKey);
        // System.out.println("");
        return result;
    }
}

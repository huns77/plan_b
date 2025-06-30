// package com.choongang.univ.internship.seminar.student.service;

// import com.choongang.univ.internship.isp.student.service.OpenAiService;
// import com.theokanning.openai.completion.chat.ChatCompletionRequest;
// import com.theokanning.openai.completion.chat.ChatCompletionResult;
// import com.theokanning.openai.completion.chat.ChatMessage;
// import com.theokanning.openai.service.OpenAiService;

// import jakarta.annotation.PostConstruct;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.stereotype.Service;

// import java.util.Arrays;
// import java.util.Collections;
// import java.util.List;
// import java.util.stream.Collectors;

// @Service
// public class OpenAiUtilService {

//     private final OpenAiService openAiService;

//     @Value("${openai.hun-api-key}")
//     private String openAiApiKey;

//     OpenAiUtilService(OpenAiService openAiService) {
//         this.openAiService = openAiService;
//     }
//     @PostConstruct
//     public void checkOpenAiKey() {
//         System.out.println("[DEBUG] ENV OPENAI_HUN_API_KEY = " + System.getenv("OPENAI_HUN_API_KEY"));
//         System.out.println("[DEBUG] @Value openAiApiKey = " + openAiApiKey);
//     }
//     public String summarizeSeminar(String content) {
//     if (openAiApiKey == null || openAiApiKey.isBlank()|| openAiApiKey.equals("default_api_key")) {
//         return "AI 요약 기능이 비활성화 되어있습니다. API Key가 설정되어 있지 않습니다.";
//     }

//     OpenAiService service = new OpenAiService(openAiApiKey);

//     ChatMessage userMessage = new com.choongang.univ.internship.isp.dto.ChatMessage(
//         "user",
//         "아래 세미나 내용을 한국어로 3문장으로 간결하고 자연스럽게 요약해줘.\r\n"
//     + "각 문장은 반드시 마침표로 끝내고, 끝날 때마다 줄바꿈(\\n)을 꼭 넣어 출력해.\r\n"
//     + "세 문장은 각각 세미나의 목적, 주요 내용, 참석 대상과 기대효과를 담아야 해.\r\n"
//     + "하이픈(-) 대신 완전한 문장으로 작성해.\r\n"
//     + "세미나 설명:\n" + content
//     );

//     ChatCompletionRequest request = ChatCompletionRequest.builder()
//             .model("gpt-3.5-turbo")
//             .messages(Collections.singletonList(userMessage))
//             .maxTokens(300)
//             .temperature(0.7)
//             .build();

//     ChatCompletionResult result = service.createChatCompletion(request);

//     String fullSummary = result.getChoices().get(0).getMessage().getContent().trim();
//     String cleanSummary = Arrays.stream(fullSummary.split("\n"))
//                                 .map(String::trim)
//                                 .filter(line -> !line.isEmpty())
//                                 .collect(Collectors.joining("\n"));
//     return cleanSummary;
// }

//     public String recommendSeminar(String keyword) {
//         if (openAiApiKey == null || openAiApiKey.isBlank() || openAiApiKey.equals("default_api_key")) {
//             return "AI 추천 기능이 비활성화 되어있습니다. API Key가 설정되어 있지 않습니다.";
//         }

//         OpenAiService service = new OpenAiService(openAiApiKey);

//         ChatMessage userMessage = new ChatMessage(
//             "user",
//             "아래 키워드를 기반으로 먼저 적힌 키워드위주로 생각하고 학생이 관심 가질 만한 세미나  **핵심 키워드**만 3개부터 5개정도까지 콤마(,)로 구분해서 한 줄로 출력해줘 "
//             +"문장 쓰지 말고 숫자나 마침표도 붙이지 말고, 줄바꿈 없이 출력해. 단어만 정확히.\n"
//             + "키워드: " + keyword
//         );

//         ChatCompletionRequest request = ChatCompletionRequest.builder()
//                 .model("gpt-3.5-turbo")
//                 .messages(Collections.singletonList(userMessage))
//                 .maxTokens(300)
//                 .temperature(0.7)
//                 .build();

//         ChatCompletionResult result = service.createChatCompletion(request);

//         String fullRecommendation = result.getChoices().get(0).getMessage().getContent().trim();
//         String cleanRecommendation = Arrays.stream(fullRecommendation.split("\n"))
//                 .map(String::trim)
//                 .filter(line -> !line.isEmpty())
//                 .collect(Collectors.joining("\n"));

//         return cleanRecommendation;
//     }

// }

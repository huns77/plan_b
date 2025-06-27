// package com.choongang.univ.internship.seminar.student.service;

// // import com.theokanning.openai.completion.chat.ChatCompletionRequest;
// // import com.theokanning.openai.completion.chat.ChatCompletionResult;
// // import com.theokanning.openai.completion.chat.ChatMessage;
// // import com.theokanning.openai.service.OpenAiService;

// // import jakarta.annotation.PostConstruct;

// // import org.springframework.beans.factory.annotation.Value;
// // import org.springframework.stereotype.Service;

// // import java.util.Arrays;
// // import java.util.Collections;
// // import java.util.List;
// // import java.util.stream.Collectors;

// public class OpenAiUtilService {
// //     // @Value("${openai.hun-api-key}")
// //     private String openAiApiKey;

// // public String summarizeSeminar(String content) {
// //     if (openAiApiKey == null || openAiApiKey.isBlank()) {
// //         return "AI 요약 기능이 비활성화 되어있습니다. API Key가 설정되어 있지 않습니다.";
// //     }

// //     OpenAiService service = new OpenAiService(openAiApiKey);

// //     ChatMessage userMessage = new ChatMessage(
// //         "user",
// //         "아래 세미나 내용을 한국어로 3문장으로 핵심만 요약해줘. "
// //       + "각 문장은 반드시 마침표로 끝내고 각 문장 뒤에 반드시 줄바꿈(\\n)을 넣어서 출력해. "
// //       + "하이픈(-) 대신 문장으로 작성해. "
// //       + "세미나 설명:\n" + content
// //     );

// //     ChatCompletionRequest request = ChatCompletionRequest.builder()
// //             .model("gpt-3.5-turbo")
// //             .messages(Collections.singletonList(userMessage))
// //             .maxTokens(300)
// //             .temperature(0.7)
// //             .build();

// //     ChatCompletionResult result = service.createChatCompletion(request);

// //     String fullSummary = result.getChoices().get(0).getMessage().getContent().trim();
// //     String cleanSummary = Arrays.stream(fullSummary.split("\n"))
// //                                 .map(String::trim)
// //                                 .filter(line -> !line.isEmpty())
// //                                 .collect(Collectors.joining("\n"));
// //     return cleanSummary;
// // }


// }

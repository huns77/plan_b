package com.choongang.univ.job.career.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.mapper.JobCareerStudentMapper;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

@Service
public class JobCareerAiServiceImpl {
    @Value("${openai.sohee.key}")
    private String apiKey;

//    // 1. @Value 어노테이션을 사용해 환경 변수 값을 주입받습니다.
//     // 만약 OPENAI_API_KEY 환경 변수가 없으면, 'DUMMY_KEY'라는 기본값을 사용합니다.
//     @Value("${OPEN_AI_SOHEE_KEY:DUMMY_KEY}")
//     private String openAiApiKey;
    @Autowired
    private JobCareerStudentMapper jobCareerStudentMapper;

    public String getApiKey() {
        return apiKey;
    }

    public String getResumeSummary(int resumeId){
        // 선생님이 공식문서 보면서 적은 코드
        // https://mvnrepository.com/artifact/com.openai/openai-java/0.30.0
        String answer = "";
        // System.out.println("????대체 왜 안돼??");
        // System.out.println("💡 현재 API KEY: [" + apiKey + "]");
        // System.out.println(getApiKey());

        if (apiKey == null || apiKey.trim().isEmpty() || !apiKey.trim().startsWith("sk-")) {
            answer = "죄송합니다. 현재 기술 점검으로 인해 AI 요약 기능 사용이 일부 제한되고 있습니다. 잠시 후 다시 시도해주시기 바랍니다. 불편을 드려 죄송합니다.";
            return answer;
        }

        // 이력서 불러오기
        JobCareerResumeDto resumeDto = jobCareerStudentMapper.findResumeById(resumeId);

        // 요금이 생각보다 너무 많이 빠져나가길래 몇 개 생략함
        String estimateResume = (String)resumeDto.getMotivation() + ", "
        + (String)resumeDto.getPersonality() + ", "
        + (String)resumeDto.getSkill() + ", "
        + (String)resumeDto.getCareerActivity() + ", "
        + (String)resumeDto.getLicense() + ", "
        + (String)resumeDto.getWorkExperience() + ", "
        + (String)resumeDto.getAwardsLog();
        // + (String)resumeDto.getCareerPlan() + ", " // 입사 후 포부
        // + (String)resumeDto.getEtcComments() + ", " // 하고싶은말

        // System.out.println(estimateResume);

        // OpenAIClient envCode = OpenAIOkHttpClient.fromEnv();
        OpenAIClient client = OpenAIOkHttpClient.builder()
                                .apiKey(apiKey)
                                .build();

        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                                                .addUserMessage("자 특정 학생의 이력서 내용을 줄 테니까 이것에 대해 500자 이내로 요약본을 출력해줘. 두 문장 정도 끝난 후에는 꼭 줄 바꿈 처리도 해줘.")
                                                .addUserMessage(": " + estimateResume)
                                                // .addUserMessage("단, 숫자로만 출력해줘.")
                                                .addUserMessage("그리고 마지막 한마디로 네가 이 이력서와 해당 지원자는 어떻다고 평가도 해줘.")
                                                .model(ChatModel.O3_MINI)
                                                .build()
                                                ;

        ChatCompletion aaa =  client.chat().completions().create(params);

        answer = aaa.choices().get(0).message().content().orElseThrow();
        System.out.println(answer);

        return answer;
    }

    public String getResumeScore(int resumeId){
        JobCareerResumeDto resumeDto = jobCareerStudentMapper.findResumeById(resumeId);

        String estimateResume = (String)resumeDto.getMotivation() + ", "
        + (String)resumeDto.getPersonality() + ", "
        + (String)resumeDto.getSkill() + ", "
        + (String)resumeDto.getCareerActivity() + ", "
        + (String)resumeDto.getLicense() + ", "
        + (String)resumeDto.getWorkExperience() + ", "
        + (String)resumeDto.getAwardsLog();


        OpenAIClient client = OpenAIOkHttpClient.builder()
                                .apiKey(apiKey)
                                .build();


        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                                                .addUserMessage("자 특정 학생의 이력서 내용을 줄 테니까 이것에 대해 네가 점수를 매겨 달라 ")
                                                .addUserMessage(": " + estimateResume)
                                                // .addUserMessage("단, 숫자로만 출력해줘.")
                                                .addUserMessage("요약본을 출력해줘.")
                                                .model(ChatModel.O3_MINI)
                                                .build()
                                                ;

        ChatCompletion aaa =  client.chat().completions().create(params);

        String answer = aaa.choices().get(0).message().content().orElseThrow();
        // System.out.println(answer);

        return answer;
    }
















    // 선생님이 공식문서 보면서 적은 코드...
    // OpenAIClient envCode = OpenAIOkHttpClient.fromEnv();
    // OpenAIClient client = OpenAIOkHttpClient.builder()
    //                         .apiKey(apiKey)
    //                         .build();
    // ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
    //                                         .addUserMessage("자 다음 2개의 정답과 제출답안을 비교해서 점수를 출력해줘")
    //                                         .addUserMessage("정답: " + "......")
    //                                         .addUserMessage("제출 답안 : " + "......")
    //                                         .addUserMessage("단, 숫자로만 출력해줘")
    //                                         .model(ChatModel.O3_MINI)
    //                                         .build()
    //                                         ;

    // ChatCompletion aaa =  client.chat().completions().create(params);
    // String answer = aaa.choices().get(0).message().content().orElseThrow();





    // 이건 교민님이 찾은 티스토리에서 복붙한거 바꾼거..
    // public String summarizeAndScore(String input) {
    //     OpenAiClient client = OpenAiClient.builder()
    //             .apiKey(apiKey)
    //             .build();

    //     String prompt = """
    //         다음 글을 요약하고, 논리성/창의성/표현력 점수를 100점 만점 기준으로 주세요.
    //         포맷:
    //         요약: ...
    //         논리성: ?점
    //         창의성: ?점
    //         표현력: ?점

    //         글:
    //         %s
    //         """.formatted(input);

    //     ChatCompletionRequest request = ChatCompletionRequest.builder()
    //             .model("gpt-3.5-turbo")
    //             .messages(List.of(new ChatMessage("user", prompt)))
    //             .build();

    //     ChatCompletionResponse response = client.chatCompletion(request);
    //     return response.getChoices().get(0).getMessage().getContent();
    // }


    // 2. 실제 OpenAI API 클라이언트 객체를 담을 변수입니다.
    // private OpenAiService openAiApiClient;

    // 3. 더미 모드인지 아닌지 상태를 저장하는 변수입니다.
    // private boolean isDummyMode = false;

    // 4. 이 메서드는 스프링이 OpenAiService 객체를 만든 직후 자동으로 실행됩니다.
    // 여기서 API 키를 확인하고, 실제 클라이언트를 만들지 더미 모드로 전환할지 결정합니다.
    // @PostConstruct
    // public void init() {
        // API 키가 'DUMMY_KEY'인지 확인합니다.
        // 이것이 바로 선생님이 말씀하신 'if(aaa)면...' 분기 처리 로직입니다.
    //     if ("DUMMY_KEY".equals(this.openAiApiKey)) {
    //         System.out.println(">>> OpenAI API Key is NOT set. Running in DUMMY mode. <<<");
    //         this.openAiApiClient = null; // API 클라이언트 객체를 만들지 않습니다.
    //         this.isDummyMode = true;
    //     } else {
    //         System.out.println(">>> OpenAI API Key FOUND. Running in REAL API mode. <<<");
    //         // API 키가 있다면, 실제 OpenAiService 객체를 생성합니다.
    //         // 선생님이 찾으라던 '사용자 개별화된 스트링'으로 객체를 만드는 방법입니다.
    //         this.openAiApiClient = new OpenAiService(this.openAiApiKey, Duration.ofSeconds(60));
    //         this.isDummyMode = false;
    //     }
    // }

    // /**
    //  * 이력서 텍스트를 분석하여 점수를 생성합니다.
    //  * 환경 변수가 없으면 더미 점수를 반환합니다.
    //  * @param resumeText 이력서 내용
    //  * @return AI가 분석한 점수(문자열) 또는 고정된 더미 점수
    //  */
    // public String generateScore(String resumeText) {
    //     // 5. 더미 모드인지 확인하여 분기 처리합니다.
    //     if (this.isDummyMode) {
    //         // 더미 모드일 경우, API 호출 없이 75점을 반환합니다.
    //         // 이렇게 하면 다른 개발자 PC에서 오류 없이 코드가 돌아갑니다.
    //         return "75";
    //     }

    //     // --- 6. 여기부터가 진짜 API 호출 코드입니다 (약 5줄). ---
    //     String prompt = "이력서 내용을 분석하여 점수를 100점 만점으로 평가해줘. 점수만 숫자 텍스트로 반환. 이력서: " + resumeText;

    //     CompletionRequest request = CompletionRequest.builder()
    //             .model("gpt-3.5-turbo-instruct")
    //             .prompt(prompt)
    //             .maxTokens(5)
    //             .build();

    //     // API를 호출하고 결과를 받아옵니다.
    //     return openAiApiClient.createCompletion(request)
    //                         .getChoices()
    //                         .get(0)
    //                         .getText()
    //                         .trim(); // 혹시 모를 공백을 제거합니다.
    // }






    // public int getScoreFromResume(String resumeText) {
    //     // 환경변수 없으면 가짜 점수
    //     if ("fake".equals(apiKey)) {
    //         return 75;
    //     }

    //     OpenAiService service = new OpenAiService(apiKey);

    //     CompletionRequest request = CompletionRequest.builder()
    //             .prompt("다음 이력서를 평가해서 0~100점으로 점수를 줘: " + resumeText)
    //             .model("text-davinci-003")
    //             .maxTokens(100)
    //             .build();

    //     CompletionResult result = service.createCompletion(request);
    //     String resultText = result.getChoices().get(0).getText();

    //     // 예: "점수는 82점입니다." → 숫자만 추출
    //     return Integer.parseInt(resultText.replaceAll("[^0-9]", ""));
    // }

}

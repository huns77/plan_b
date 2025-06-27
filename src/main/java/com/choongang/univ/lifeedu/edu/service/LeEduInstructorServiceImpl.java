package com.choongang.univ.lifeedu.edu.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// import org.json.JSONArray;
// import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeGradeTableMetaDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureArticleDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentGradeDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduInstructorSqlMapper;

@Service
public class LeEduInstructorServiceImpl {

    @Autowired
    private LeEduInstructorSqlMapper leEduInstructorSqlMapper;
    
    @Value("${OPENAI_API_KEY_KOOKYOMIN:DEFAULT_KEY}")
    private String openaiApiKey;

    @Autowired
    private RestTemplate restTemplate;

    public List<LeLectureSectionDto> getAllLectureSectionList (int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureSectionList(lecturerId);
    }

    public List<LeLectureDto> getAllLectureList(int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureList(lecturerId);
    }

    public LeLecturerDto getLecturerByExRelationId(int exRelationId) {
        return leEduInstructorSqlMapper.getLecturerByExRelationId(exRelationId);
    }

    public LeLectureDto getLectureById(int id) {
        return leEduInstructorSqlMapper.getLectureById(id);
    }

    public LeLectureSectionDto getLectureSectionById(int sectionId) {
        return leEduInstructorSqlMapper.getLectureSectionById(sectionId);
    }
    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getLectureTimeListBySectionId(sectionId);
    }

    public List<LeStudentDto> getStudentListBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getStudentListBySectionId(sectionId);
    }

    public int getStudentCountBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getStudentCountBySectionId(sectionId);
    }

    public void createAttendence(LeAttendenceDto leAttendenceDto) {
        LeAttendenceDto existing = leEduInstructorSqlMapper.findAttendence(leAttendenceDto);
        if (existing == null) {
            leEduInstructorSqlMapper.createAttendence(leAttendenceDto);
        } else {
            leEduInstructorSqlMapper.updateAttendence(leAttendenceDto);
        }
    }

    public LeAttendenceDto findAttendence(LeAttendenceDto leAttendenceDto) {
        return leEduInstructorSqlMapper.findAttendence(leAttendenceDto);
    }

    public LeEnrollmentDto getEnrollmentBySectionIdAndStudentId(int studentId, int sectionId) {
        return leEduInstructorSqlMapper.getEnrollmentBySectionIdAndStudentId(sectionId, studentId);
    }

    public void registerExam(LeExamDto leExamDto) {
        leEduInstructorSqlMapper.registerExam(leExamDto);
    }

    public void registerQuestion(LeQuestionDto leQuestionDto) {
        leEduInstructorSqlMapper.registerQuestion(leQuestionDto);
    }

    public List<LeExamDto> getExamByLectureSectionId(int lectureSectionId) {
        return leEduInstructorSqlMapper.getExamByLectureSectionId(lectureSectionId);
    }
    public List<LeQuestionDto> getQuestionByExamId(int examId) {
        return leEduInstructorSqlMapper.getQuestionByExamId(examId);
    }

    public void deleteExam(int examId) {
        leEduInstructorSqlMapper.deleteQuestionsByExamId(examId); // 문제 먼저 삭제
        leEduInstructorSqlMapper.deleteExam(examId);
    }

    public void deleteQuestion(int questionId) {
        leEduInstructorSqlMapper.deleteQuestion(questionId);
    }

    public void updateQuestion(LeQuestionDto dto) {
        leEduInstructorSqlMapper.updateQuestion(dto);
    }

    public void registerAssignment(LeAssignmentDto leAssignmentDto) {
        leEduInstructorSqlMapper.registerAssignment(leAssignmentDto);
    }

    public void updateAssignment(LeAssignmentDto leAssignmentDto) {
        leEduInstructorSqlMapper.updateAssignment(leAssignmentDto);
    }

    public void deleteAssignment(int assignmentId) {
        leEduInstructorSqlMapper.deleteAssignment(assignmentId);
    }

    public LeAssignmentDto getAssignmentById(int assignmentId) {
        return leEduInstructorSqlMapper.getAssignmentById(assignmentId);
    }

    public List<LeAssignmentDto> getAssignmentsByLectureSectionId(int lectureSectionId) {
        return leEduInstructorSqlMapper.getAssignmentsByLectureSectionId(lectureSectionId);
    }

    public LeAssignmentSubmissionDto selectAssignmentSubmissionByStudentIdAndAssignmentId(int studentId, int assignmentId) {
        return leEduInstructorSqlMapper.selectAssignmentSubmissionByStudentIdAndAssignmentId(studentId, assignmentId);
    }

    public void updateReceivedScore(LeAssignmentSubmissionDto leAssignmentSubmissionDto) {
        leEduInstructorSqlMapper.updateReceivedScore(leAssignmentSubmissionDto);
    }

    public Integer getScoreByStudentIdAndExamId(int studentId, int examId) {
        return leEduInstructorSqlMapper.getScoreByStudentIdAndExamId(studentId, examId);
    }

    public Integer getTotalScoreByExamId(int examId) {
        return leEduInstructorSqlMapper.getTotalScoreByExamId(examId);
    }

    public LeGradeTableMetaDto getGradeListByLectureSection(int lectureSectionId) {
        LeGradeTableMetaDto result = new LeGradeTableMetaDto();

        // 1. 강의 정보
        LeLectureSectionDto section = leEduInstructorSqlMapper.getLectureSectionById(lectureSectionId);
        LeLectureDto lecture = leEduInstructorSqlMapper.getLectureById(section.getLectureId());

        // 2. 과제 / 시험 전체 목록
        List<LeAssignmentDto> assignmentList = leEduInstructorSqlMapper.getAssignmentsByLectureSectionId(lectureSectionId);
        List<LeExamDto> examList = leEduInstructorSqlMapper.getExamByLectureSectionId(lectureSectionId);

        result.setAssignmentList(assignmentList);
        result.setExamList(examList);

        // 3. 학생 목록
        List<LeStudentDto> studentList = leEduInstructorSqlMapper.getStudentListBySectionId(lectureSectionId);
        List<LeStudentGradeDto> gradeList = new ArrayList<>();

        for (LeStudentDto student : studentList) {
            LeStudentGradeDto grade = new LeStudentGradeDto();
            int studentId = student.getId();
            LeEnrollmentDto enroll = leEduInstructorSqlMapper.getEnrollmentBySectionIdAndStudentId(lectureSectionId, studentId);
            grade.setStudentId(studentId);
            grade.setStudentName(student.getName());
            grade.setPassed(enroll.isPassed());
            grade.setEnrollmentId(enroll.getId());

            // --- 3-1. 출석 점수 계산 ---
            List<LeAttendenceDto> attendences = leEduInstructorSqlMapper.findAllAttendenceById(enroll.getId());
            double totalSession = section.getTotalSession();
            double presentScore = 0;

            // 1. 저장된 출석 점수 계산
            for (LeAttendenceDto dto : attendences) {
                switch (dto.getStatus()) {
                    case "PRESENT": presentScore += 1; break;
                    case "LATE":
                    case "LEAVE": presentScore += 0.5; break;
                    default: break;
                }
            }

            // 2. 출석이 저장되지 않은 일수는 전원 출석 처리
            int recordedSessions = attendences.size();
            int unrecordedSessions = (int) totalSession - recordedSessions;
            if (unrecordedSessions > 0) {
                presentScore += unrecordedSessions;
            }

            double attendenceRatio = lecture.getAttendenceRatio() / 100.0;
            double attendenceScore = (totalSession == 0) ? 0 : (presentScore / totalSession) * 100;
            grade.setAttendenceScore(attendenceScore * attendenceRatio);


            // --- 3-2. 과제 점수 계산 ---
            Map<Integer, Integer> assignmentScores = new HashMap<>();
            double assignmentTotal = 0;

            for (LeAssignmentDto a : assignmentList) {
                LeAssignmentSubmissionDto submission = leEduInstructorSqlMapper.selectAssignmentSubmissionByStudentIdAndAssignmentId(student.getId(), a.getId());

                Integer totalScoreObj = a.getScore(); // 과제 총점
                int totalScore = (totalScoreObj != null) ? totalScoreObj : 0;

                int score = (submission != null && submission.getReceivedScore() != null) ? submission.getReceivedScore() : 0;

                // 정규화 점수 계산
                double normalizedScore = (totalScore > 0) ? ((double) score / totalScore) * 100 : 0;

                assignmentScores.put(a.getId(), score);  // 원점수 저장
                assignmentTotal += normalizedScore;
            }

            double assignmentAvg = assignmentList.size() > 0 ? assignmentTotal / assignmentList.size() : 0;
            grade.setAssignmentScores(assignmentScores);

            // --- 3-3. 시험 점수 계산 ---
            Map<Integer, Integer> examScores = new HashMap<>();
            double examTotal = 0;
            for (LeExamDto e : examList) {
                Integer scoreObj = leEduInstructorSqlMapper.getScoreByStudentIdAndExamId(student.getId(), e.getId());
                int score = (scoreObj != null) ? scoreObj : 0;
                Integer totalScoreObj = leEduInstructorSqlMapper.getTotalScoreByExamId(e.getId()); // 시험 총점
                int totalScore = (totalScoreObj != null) ? totalScoreObj : 0;

                double normalizedScore = (totalScore > 0) ? ((double) score / totalScore) * 100 : 0;
                examScores.put(e.getId(), score);  // 원점수는 그대로 저장

                examTotal += normalizedScore;
            }
            double examAvg = examList.size() > 0 ? examTotal / examList.size() : 0;
            grade.setExamScores(examScores);

            // --- 3-4. 총점 계산 ---
            double totalScore = 
                grade.getAttendenceScore()
                + assignmentAvg * (lecture.getAssignmentRatio() / 100.0)
                + examAvg * (lecture.getExamRatio() / 100.0);
            grade.setTotalScore(totalScore);

            gradeList.add(grade);
        }

        result.setStudentGrades(gradeList);
        return result;
    }

    public void updateIsPassed(int enrollmentId, boolean isPassed) {
        leEduInstructorSqlMapper.updateIsPassed(enrollmentId, isPassed);
    }

    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationByLectureId(int lectureId) {
        return leEduInstructorSqlMapper.getLectureEvaluationByLectureId(lectureId);
    }

    public List<LeLectureEvaluationAnswerDto> getLectureEvaluationAnswerByQuestionId(int lectureEvaluationQuestionId) {
        return leEduInstructorSqlMapper.getLectureEvaluationAnswerByQuestionId(lectureEvaluationQuestionId);
    }

    public LeLectureDto getLectureBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getLectureBySectionId(sectionId);
    }

    public void registerArticle(LeLectureArticleDto dto) {
        leEduInstructorSqlMapper.insertArticle(dto);
    }

    public void updateArticle(LeLectureArticleDto dto) {
        leEduInstructorSqlMapper.updateArticle(dto);
    }

    public void deleteArticle(int id) {
        leEduInstructorSqlMapper.deleteArticle(id);
    }

    public LeLectureArticleDto getArticleById(int id) {
        return leEduInstructorSqlMapper.getArticleById(id);
    }

    public List<LeLectureArticleDto> getAllArticleList(int lectureSectionId) {
        return leEduInstructorSqlMapper.getAllArticleList(lectureSectionId);
    }

    public Map<String, Object> scoreByGpt(int assignmentId, int assignmentSubmissionId) {
        LeAssignmentDto leAssignmentDto = leEduInstructorSqlMapper.getAssignmentById(assignmentId);
        LeAssignmentSubmissionDto leAssignmentSubmissionDto = leEduInstructorSqlMapper.getAssignmentSubmissionById(assignmentSubmissionId);
    
        Map<String, Object> map = new HashMap<>();

        System.out.println(openaiApiKey);

        if (openaiApiKey.equals("DEFAULT_KEY")) {
            map.put("point", 0);
            map.put("reason", "API KEY 없음");
            return map;
        }

        String question = leAssignmentDto.getDescription();
        String answer = leAssignmentDto.getAnswer();
        int score = leAssignmentDto.getScore(); // 배점
        String submission = leAssignmentSubmissionDto.getAnswer();

        String prompt = """
        다음은 단답형 채점입니다.
        문제: %s
        배점: %d
        정답: %s
        제출된 답안: %s

        위 제출된 답안이 정답에 얼마나 부합하는지 0점~배점으로 평가해줘.
        다음 형식으로만 응답해줘:
        {
          "point": 숫자,1
          "reason": "설명"
        }
        """.formatted(question, score, answer, submission);

        // API 사용
        // try {
        //     HttpHeaders headers = new HttpHeaders();
        //     headers.setContentType(MediaType.APPLICATION_JSON);
        //     headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        //     headers.set("Authorization", "Bearer " + openaiApiKey);

        //     JSONObject messageSystem = new JSONObject();
        //     messageSystem.put("role", "system");
        //     messageSystem.put("content", "너는 교사의 도우미 채점자야. 모든 답변은 JSON 형식으로만 해줘.");

        //     JSONObject messageUser = new JSONObject();
        //     messageUser.put("role", "user");
        //     messageUser.put("content", prompt);

        //     JSONObject requestBody = new JSONObject();
        //     requestBody.put("model", "gpt-4o-2024-05-13");
        //     requestBody.put("messages", new JSONArray(Arrays.asList(messageSystem, messageUser)));

        //     HttpEntity<String> request = new HttpEntity<>(requestBody.toString(), headers);
        //     String apiEndpoint = "https://api.openai.com/v1/chat/completions";

        //     ResponseEntity<String> response = restTemplate.postForEntity(apiEndpoint, request, String.class);

        //     if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
        //         JSONObject json = new JSONObject(response.getBody());
        //         String content = json
        //             .getJSONArray("choices")
        //             .getJSONObject(0)
        //             .getJSONObject("message")
        //             .getString("content")
        //             .trim();

        //         // 응답 내용 파싱
        //         JSONObject resultJson = new JSONObject(content);
        //         map.put("point", resultJson.getInt("point"));
        //         map.put("reason", resultJson.getString("reason"));
        //     } else {
        //         map.put("point", 0);
        //         map.put("reason", "응답 실패: " + response.getStatusCode());
        //     }
        // } catch (Exception e) {
        //     e.printStackTrace();
        //     map.put("point", 0);
        //     map.put("reason", "예외 발생: " + e.getMessage());
        // }

        return map;
    }
}

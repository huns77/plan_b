package com.choongang.univ.lifeedu.edu.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeAnswerSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeRefundDto;
import com.choongang.univ.lifeedu.edu.service.LeEduStudentServiceImpl;

@RestController
@RequestMapping("api/exRelation/lifeEduStudent")
public class RestEduStudentController {

    @Autowired
    private LeEduStudentServiceImpl leEduStudentService;

    // 수강 중인 과목 리스트
    @RequestMapping("getLectureInProgressList")
    public List<Map<String, Object>> getLectureInProgressList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureInProgressList = leEduStudentService.getLectureInProgressList(studentId);
        
        return lectureInProgressList;
    }

    // 수강 대기 중인 과목 리스트
    @RequestMapping("getLectureWaitingList")
    public List<Map<String, Object>> getLectureWaitingList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureWaitingList = leEduStudentService.getLectureWaitingList(studentId);
        
        return lectureWaitingList;
    }

    // 수강 완료한 과목 리스트
    @RequestMapping("getLectureCompletedList")
    public List<Map<String, Object>> getLectureCompletedList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureCompletedList = leEduStudentService.getLectureCompletedList(studentId);
        
        return lectureCompletedList;
    }

    // 수강 신청 목록들
    @RequestMapping("getLectureApplyList")
    public List<Map<String, Object>> getLectureApplyList(
        @RequestParam("studentId") int studentId,
        @RequestParam(value = "condition", required = false) String condition,
        @RequestParam(value = "keyword", required = false) String keyword
    ) {
        // System.out.println("fsdf - " + leEduStudentService.getLectureApplyList(studentId, condition, keyword)); 
        return leEduStudentService.getLectureApplyList(studentId, condition, keyword);
    }
    
    // @RequestMapping("getLectureApplyList")
    // public Map<String, Object> getLectureApplyList(
    //     @RequestParam("studentId") int studentId,
    //     @RequestParam(value = "condition", required = false) String condition,
    //     @RequestParam(value = "keyword", required = false) String keyword,
    //     @RequestParam(value = "page", defaultValue = "1") int page
    // ) {
        
    //     // 페이징된 강의 목록
    //     List<Map<String, Object>> dataList = leEduStudentService.getLectureApplyList(studentId, condition, keyword, page);

    //     // 총 개수 → 페이지 수 계산
    //     int totalCount = leEduStudentService.getLectureApplyListCount(condition, keyword);
    //     int lastPage = (int) Math.ceil(totalCount / 10.0);
    //     int startPage = ((page - 1) / 5) * 5 + 1;
    //     int endPage = ((page-1)/5+1)*5;

    //     if(endPage > lastPage) {
    //         endPage = lastPage;
    //     }

    //     // 응답 구성
    //     Map<String, Object> result = new HashMap<>();
    //     result.put("lectures", dataList);
    //     result.put("totalCount", totalCount);
    //     result.put("currentPage", page);
    //     result.put("lastPage", lastPage);
    //     result.put("startPage", startPage);
    //     result.put("endPage", endPage);

    //     return result;
    // }


    // 환불 신청할 때의 관련 자료
    @RequestMapping("showRefundInfo")
    public Map<String, Object> showRefundInfo(@RequestParam("paymentId") int paymentId) {
        Map<String, Object> refundInfoData = leEduStudentService.getRefundModalInfoData(paymentId);
        
        return refundInfoData;
    }

    // 강의 신청한 결제 정보
    @RequestMapping("showBillDetail")
    public Map<String, Object> showBillDetail(@RequestParam("paymentId") int paymentId) {
        Map<String, Object> lePaymentData = leEduStudentService.getPaymentData(paymentId);

        return lePaymentData;
    }

    // 미납된 강의 신청 목록들
    @RequestMapping("getUnpaidList")
    public List<Map<String, Object>> getUnpaidList(
        @RequestParam("studentId") int studentId) {

            List<Map<String, Object>> getUnpaidData = leEduStudentService.getUnpaidListByStudentId(studentId);

            return getUnpaidData;
    }

    // 완납된 강의 신청 목록들
    @RequestMapping("getPaidList")
    public List<Map<String, Object>> getPaidList(
        @RequestParam("studentId") int studentId) {

            List<Map<String, Object>> getPaidData = leEduStudentService.getPaidListByStudentId(studentId);

            return getPaidData;
    }

    // 신청할 강의 정보 목록
    @RequestMapping("showEnrollmentAgreeInfo")
    public Map<String, Object> showEnrollmentAgreeInfo(
        @RequestParam("studentId") int studentId,
        @RequestParam("lectureSectionId") int lectureSectionId
    ) {
        Map<String, Object> getEnrollmentLectureData = leEduStudentService.getEnrollmentLectureData(lectureSectionId, studentId);

        return getEnrollmentLectureData;
    }

    // 강의 신청
    @RequestMapping("enrollmentInLecture")
    public Map<String, Object> enrollmentInLecture(
        @RequestParam("studentId") int studentId,
        @RequestParam("lectureSectionId") int lectureSectionId
    ) {
        Map<String, Object> map = new HashMap<>();

        LeEnrollmentDto leEnrollmentDto = new LeEnrollmentDto();
        leEnrollmentDto.setStudentId(studentId);
        leEnrollmentDto.setLectureSectionId(lectureSectionId);

        leEduStudentService.enrollmentInLecture(leEnrollmentDto);

        map.put("result", "suceess");

        return map;
    }

    // 환불 신청
    @RequestMapping("realRefundLecture")
    public Map<String, Object> realRefundLecture(@ModelAttribute LeRefundDto leRefundDto) {
        Map<String, Object> map = new HashMap<>();

        leEduStudentService.refundLecture(leRefundDto);

        return map;
    }

    // 환불 관련 강의 목록들
    @RequestMapping("getRefundList")
    public List<Map<String, Object>> getRefundList(@RequestParam("studentId") int studentId) {

        List<Map<String, Object>> getRefundData = leEduStudentService.getRefundListByStudentId(studentId);

        // System.out.println("getRefundData - " + getRefundData);

        return getRefundData;
    }

    // 시험 목록들
    // @RequestMapping("getLectureExam")
    // public List<LeExamDto> getLectureExam(@RequestParam("enrollmentId") int enrollmentId) {
    //     return leEduStudentService.getLectureExamList(enrollmentId);
    // // }
    @RequestMapping("getLectureExam")
    public List<Map<String, Object>> getLectureExam(
            @RequestParam("enrollmentId") int enrollmentId,
            @RequestParam("studentId") int studentId) {
                // System.out.println("sdfsdf - " + leEduStudentService.getExamScoreList(enrollmentId, studentId));
        return leEduStudentService.getExamScoreList(enrollmentId, studentId);
    }
    
    // 시험 문제들 
    @RequestMapping("getExamQuestion")
    public List<LeQuestionDto> getExamQuestion(@RequestParam("examId") int examId) {
        return leEduStudentService.getExamQuestionList(examId);
    }

    // 시험 문제 답안 제출
    @RequestMapping("submitExam")
    public void submitExam(
        @RequestBody List<LeAnswerSubmissionDto> answerList
    ) {
        leEduStudentService.insertExamAnswer(answerList);
    }

    // 분반 시험 상태 확인
    @RequestMapping("lectureExamStatus")
    public Map<String, Object> lectureExamStatus(
        @RequestParam("examId") int examId,
        @RequestParam("studentId") int studentId
    ) {
        return leEduStudentService.getExamStatus(examId, studentId);
    }


    // 시험 id로 해당 분반 강의 정보 가져오기
    @RequestMapping("getEnrollmentDataByExamId")
    public LeEnrollmentDto getEnrollmentDataByExamId(
        @RequestParam("examId") int examId,
        @RequestParam("studentId") int studentId) {
        return leEduStudentService.getEnrollmentDataByExamId(examId, studentId);
    }   

    // 과제 목록들
    @RequestMapping("getLectureAssignment")
    public List<Map<String, Object>> getLectureAssignment(
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId) {
        return leEduStudentService.getAssignmentScoreList(enrollmentId, studentId);
    }

    // 과제에 대한 정보들
    @RequestMapping("getAssignment")
    public Map<String, Object> getAssignment(@RequestParam("assignmentId") int assignmentId) {
        return leEduStudentService.getAssignmentLectureData(assignmentId);
    }

    // 과제 제출 
    @RequestMapping("submitAssignment")
    public void submitAssignment(@ModelAttribute LeAssignmentSubmissionDto leAssignmentSubmissionDto) {
        leEduStudentService.insertAssignmentAnswer(leAssignmentSubmissionDto);
    }

    // 분반 과제 상태 확인
    @RequestMapping("lectureAssignmentStatus")
    public Map<String, Object> lectureAssignmentStatus(
        @RequestParam("assignmentId") int assignmentId,
        @RequestParam("studentId") int studentId
    ) {
        return leEduStudentService.getAssignmentStatus(studentId, assignmentId);
    }

    // 과제 id로 해당 분반 강의 정보 가져오기
    @RequestMapping("getEnrollmentDataByAssignmentId")
    public LeEnrollmentDto getEnrollmentDataByAssignmentId(
        @RequestParam("assignmentId") int assignmentId,
        @RequestParam("studentId") int studentId) {
        return leEduStudentService.getEnrollmentDataByAssignmentId(assignmentId, studentId);
    }   
    

    // 수강 id로 해당 강의의 설문 목록 가져오기
    @RequestMapping("getLectureEvaluationQuestion")
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestion(@RequestParam("enrollmentId") int enrollmentId) {
        return leEduStudentService.getLectureEvaluationQuestionList(enrollmentId);
    }
    
    // 설문 제출
    @RequestMapping("submitEvaluation")
    public void submitEvaluation(@RequestBody List<LeLectureEvaluationAnswerDto> answerList) {
        leEduStudentService.insertLectureEvaluationAnswers(answerList);
    }

    // 출결 정보
    @RequestMapping("getAttendance")
    public List<Map<String, Object>> getAttendance(@RequestParam("enrollmentId") int enrollmentId) {
        return leEduStudentService.getLectureAttendenceData(enrollmentId);
    }

    // 성적 중 과제 성적 리스트
    @RequestMapping("getScoreAssignment")
    public List<Map<String, Object>> getScoreAssignment(
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
    ) {

        // System.out.println("dsfds - " + leEduStudentService.getScoreAssignmentList(studentId, enrollmentId));
        return leEduStudentService.getScoreAssignmentList(studentId, enrollmentId);
    }

    // 수강 id로 분반 정보 가져오기
    @RequestMapping("getLectureSectionData")
    public LeLectureSectionDto getLectureSectionData(@RequestParam("enrollmentId") int enrollmentId) {
        return leEduStudentService.getLectureDataByErollmentId(enrollmentId);
    }
    
    // 성적 중 시험 성적 리스트
    @RequestMapping("getScoreExam")
    public List<Map<String, Object>> getScoreExam(
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
    ) {
        return leEduStudentService.getScoreExamList(studentId, enrollmentId);
    }

    // 분반별 게시글 목록 불러오기
    @RequestMapping("getLectureArticle")
    public List<Map<String, Object>> getLectureArticle(@RequestParam("enrollmentId") int enrollmentId) {
        return leEduStudentService.getLectureArticleList(enrollmentId);
    }

    // 분반 별 설문 있는지/했는지 확인
    @RequestMapping("getLectureEvaluation")
    public Map<String, Object> getLectureEvaluation(
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
    ) {
        Map<String, Object> map = new HashMap<>();

        boolean evaluationAnswerCheck = leEduStudentService.getLectureEvaluationAnswerCheck(studentId, enrollmentId);
        boolean evaluationQuestionCheck = leEduStudentService.getLectureEvaluationQuestionCheck(enrollmentId);

        map.put("evaluationAnswerCheck", evaluationAnswerCheck);
        map.put("evaluationQuestionCheck" ,evaluationQuestionCheck);

        return map;
    }

    // 강의 상세 정보 확인
    @RequestMapping("showLectureDetailInfo")
    public Map<String, Object> showLectureDetailInfo(@RequestParam("lectureSectionId") int lectureSectionId) {
        Map<String, Object> getLectureData = leEduStudentService.getLectureData(lectureSectionId);

        return getLectureData;
    }
    
    // 강의 상세 정보 확인 - 수강 id로
    @RequestMapping("showLectureInfo")
    public Map<String, Object> showLectureInfo(@RequestParam("enrollmentId") int enrollmentId) {
        Map<String, Object> getLectureData = leEduStudentService.getLectureData2(enrollmentId);

        return getLectureData;
    }

    // 성적 정보 가져오기
    @RequestMapping("getScoreAttendance")
    public Map<String, Object> getScoreAttendance(
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
    ) {
        return leEduStudentService.getScoreAttendance(studentId, enrollmentId);
    }

    // 조회수 올리기
    @RequestMapping("updateReadCount")
    public Map<String, Object> updateReadCount(@RequestParam("lectureArticleId") int lectureArticleId) {
        Map<String, Object> map = new HashMap<>();

        leEduStudentService.updateReadCount(lectureArticleId);
        
        map.put("lectureArticleDto", leEduStudentService.getLectureArticleDto(lectureArticleId));
        map.put("restult", "success");

        System.out.println("lectureArticleDto - " + leEduStudentService.getLectureArticleDto(lectureArticleId));

        return map;
    }

    // 수료 여부 확인
    @RequestMapping("lectureIsPass")
    public LeEnrollmentDto lectureIsPass(
        @RequestParam("studentId") int studentId, 
        @RequestParam("enrollmentId") int enrollmentId) {
            return leEduStudentService.getLectureIsPass(studentId, enrollmentId);
    }

}

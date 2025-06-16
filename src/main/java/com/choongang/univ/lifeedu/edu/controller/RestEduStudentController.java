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
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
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
    public List<Map<String, Object>> getLectureApplyList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureApplyData = leEduStudentService.getLectureApplyList(studentId);

        return lectureApplyData;
    }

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
        Map<String, Object> getEnrollmentLectureData = leEduStudentService.getEnrollmentLectureData(lectureSectionId);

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
    @RequestMapping("getLectureExam")
    public List<LeExamDto> getLectureExam(@RequestParam("enrollmentId") int enrollmentId) {
        return leEduStudentService.getLectureExamList(enrollmentId);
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

        // for (LeAnswerSubmissionDto dto : answerList) {
        //     System.out.println("✅ 받은 답안: " + dto);
        // }
        leEduStudentService.insertExamAnswer(answerList);
    }

    @RequestMapping("getEnrollmentData")
    public LeEnrollmentDto getEnrollmentData(@RequestParam("examId") int examId) {
        return leEduStudentService.getEnrollmentData(examId);
    }    
}

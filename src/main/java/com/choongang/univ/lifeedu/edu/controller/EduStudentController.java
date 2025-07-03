package com.choongang.univ.lifeedu.edu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduStudentServiceImpl;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class EduStudentController {

    @Autowired
    private LeEduStudentServiceImpl leEduStudentService;

    // 테스트
    @RequestMapping("testPage")
    public String testPage(
        HttpSession session,
        Model model) {

            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        return "lifeedu/testPage";
    }

    // 교육 홈
    @RequestMapping("education")
    public String education(
        HttpSession session,
        Model model
        ) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        // System.out.println("sessionLeStudentDto = " + sessionLeStudentDto);
            if (sessionLeStudentDto == null)
            {
                return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/education";
            }
        // System.out.println("sessionLeStudentDto = " + sessionLeStudentDto);
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            Map<String, Object> enrollmentCountData = leEduStudentService.getEnrollmentCountData(sessionLeStudentDto.getId());
            
            model.addAttribute("enrollmentCountData", enrollmentCountData);

        return "lifeedu/edu/student/mainPage";
    }

    // 강의 신청
    @RequestMapping("courseApply")
    public String courseApply(
        Model model,
        HttpSession session) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

            if (sessionLeStudentDto == null)
            {
                return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/courseApply";
            }

            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            // List<Map<String, Object>> lectureApplyData = leEduStudentService.getLectureApplyList(sessionLeStudentDto.getId());

            // model.addAttribute("lectureApplyData", lectureApplyData);
        return "lifeedu/edu/student/courseApply";
    }

    // 과목 홈
    @RequestMapping("education/classroom")
    public String classroom(
        Model model,
        HttpSession session, 
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
        ) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
            // LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto = leEduStudentService.getLectureEvaluationQuestionText(enrollmentId);

            model.addAttribute("classroomData", classroomData);
            // model.addAttribute("leLectureEvaluationQuestionDto", leLectureEvaluationQuestionDto);

        return "lifeedu/edu/student/classroom";
    }

    // 학사 관리
    @RequestMapping("management")
    public String management(
        HttpSession session,
        Model model) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            if (sessionLeStudentDto == null)
            {
                return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/management";
            }
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        return "lifeedu/edu/student/management";
    }

    // 환불 신청 페이지
    @RequestMapping("management/refundLecturePage")
    public String refundLecturePage(
        HttpSession session,
        Model model,
        @RequestParam("paymentId") int paymentId,
        @RequestParam("studentId") int studentId) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            Map<String, Object> getRefundData = leEduStudentService.getRefundLectureData(paymentId);

            model.addAttribute("getRefundData", getRefundData);

        return "lifeedu/edu/student/refundLecturePage";
    }
    
    // 시험 문제 보는 페이지
    @RequestMapping("education/classroom/examDetailPage") 
    public String examDetailPage(
        HttpSession session,
        Model model,
        @RequestParam("examId") int examId,
        @RequestParam("studentId") int studentId
    ) {
        // Map<String, Object> getExamData = leEduStudentService.getExamLectureData(examId);
        LeLectureDto classroomData = leEduStudentService.getLectureDataByExamId(examId, studentId);
        LeExamDto examData = leEduStudentService.getExamDto(examId);

        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        // model.addAttribute("getExamData", getExamData);
        model.addAttribute("classroomData", classroomData);
        model.addAttribute("examData", examData);
        return "lifeedu/edu/student/examDetailPage";
    }

    // 과제 내용 보는 페이지
    @RequestMapping("education/classroom/assignmentDetailPage") 
    public String assignmentDetailPage(
        HttpSession session,
        Model model,
        @RequestParam("assignmentId") int assignmentId,
        @RequestParam("studentId") int studentId
    ) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        LeLectureDto classroomData = leEduStudentService.getLectureDataByAssignmentId(assignmentId, studentId);

        // Map<String, Object> getAssignmentData = leEduStudentService.getAssignmentLectureData(assignmentId);

        // model.addAttribute("getAssignmentData", getAssignmentData);/
        model.addAttribute("classroomData", classroomData);

        return "lifeedu/edu/student/assignmentDetailPage";
    }

    // 과목 홈에서 게시판 보는 페이지
    @RequestMapping("education/classroom/boardPage")
    public String boardPage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        model.addAttribute("classroomData", classroomData);
        return "lifeedu/edu/student/boardPage";
    }

    // 과목 홈에서 출결 보는 페이지
    @RequestMapping("education/classroom/attendancePage")
    public String attendancePage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        model.addAttribute("classroomData", classroomData);
        return "lifeedu/edu/student/attendancePage";
    }
    
    // 과목 홈에서 출결 보는 페이지
    @RequestMapping("education/classroom/assignmentPage")
    public String assignmentPage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        model.addAttribute("classroomData", classroomData);
        return "lifeedu/edu/student/assignmentPage";
    }

    // 과목 홈에서 시험 보는 페이지
    @RequestMapping("education/classroom/examPage")
    public String examPage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        model.addAttribute("classroomData", classroomData);
        return "lifeedu/edu/student/examPage";
    }

    // 과목 홈에서 성적 보는 페이지
    @RequestMapping("education/classroom/gradePage")
    public String gradePage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        model.addAttribute("classroomData", classroomData);
        return "lifeedu/edu/student/gradePage";
    }

    // 과목 홈에서 설문 보는 페이지
    @RequestMapping("education/classroom/surveyPage")
    public String surveyPage(
        HttpSession session,
        Model model,
        @RequestParam("enrollmentId") int enrollmentId,
        @RequestParam("studentId") int studentId
    ) {

        Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);
        LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto = leEduStudentService.getLectureEvaluationQuestionText(enrollmentId);

        model.addAttribute("classroomData", classroomData);
        model.addAttribute("leLectureEvaluationQuestionDto", leLectureEvaluationQuestionDto);

        return "lifeedu/edu/student/surveyPage";
    }
}

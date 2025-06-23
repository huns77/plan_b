package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    // @RequestMapping("education")
    // public String education(
    //     HttpSession session,
    //     Model model,
    //     @RequestParam("id") int id) {
    //         LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

    //         model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

    //         // LeStudentDto leStudentLoginInfo = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
    //         Map<String, Object> enrollmentCountData = leEduStudentService.getEnrollmentCountData(id);
            
    //         model.addAttribute("enrollmentCountData", enrollmentCountData);
    //         // model.addAttribute("leStudentLoginInfo", leStudentLoginInfo);

    //     return "lifeedu/edu/student/mainPage"; 
    // }


    @RequestMapping("education")
    public String education(
        HttpSession session,
        Model model
        ) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        System.out.println("sessionLeStudentDto = " + sessionLeStudentDto);
            if (sessionLeStudentDto == null)
            {
                return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/education";
//                redirectUrl=/internship/isp/student/internshipApplication
            }
        System.out.println("sessionLeStudentDto = " + sessionLeStudentDto);
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            // LeStudentDto leStudentLoginInfo = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            Map<String, Object> enrollmentCountData = leEduStudentService.getEnrollmentCountData(sessionLeStudentDto.getId());
            
            model.addAttribute("enrollmentCountData", enrollmentCountData);
            // model.addAttribute("leStudentLoginInfo", leStudentLoginInfo);

        return "/lifeedu/edu/student/mainPage";
    }


    @RequestMapping("courseApply")
    public String courseApply(
        Model model,
        HttpSession session,
        @RequestParam("studentId") int studentId) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

            List<Map<String, Object>> lectureApplyData = leEduStudentService.getLectureApplyList(studentId);

            model.addAttribute("lectureApplyData", lectureApplyData);
        return "lifeedu/edu/student/courseApply";
    }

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
            LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto = leEduStudentService.getLectureEvaluationQuestionText(enrollmentId);

            model.addAttribute("classroomData", classroomData);
            model.addAttribute("leLectureEvaluationQuestionDto", leLectureEvaluationQuestionDto);

        return "lifeedu/edu/student/classroom";
    }

    // @RequestMapping("education/management")
    // public String management(
    //     HttpSession session,
    //     Model model,
    //     @RequestParam("studentId") int studentId) {
    //         LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
    //         model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

    //     return "lifeedu/edu/student/management";
    // }

    @RequestMapping("education/management")
    public String management(
        HttpSession session,
        Model model) {
            LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
            if (sessionLeStudentDto == null)
            {
                return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/education/management";
            }
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        return "lifeedu/edu/student/management";
    }

    @RequestMapping("education/refundLecturePage")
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
    
    @RequestMapping("education/classroom/examPage") 
    public String examPage(
        HttpSession session,
        Model model,
        @RequestParam("examId") int examId,
        @RequestParam("studentId") int studentId
    ) {
        Map<String, Object> getExamData = leEduStudentService.getExamLectureData(examId);

        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        model.addAttribute("getExamData", getExamData);
        return "lifeedu/edu/student/examPage";
    }

    @RequestMapping("education/classroom/assignmentPage") 
    public String assignmentPage(
        HttpSession session,
        Model model,
        @RequestParam("assignmentId") int assignmentId,
        @RequestParam("studentId") int studentId
    ) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        Map<String, Object> getAssignmentData = leEduStudentService.getAssignmentLectureData(assignmentId);

        model.addAttribute("getAssignmentData", getAssignmentData);

        return "lifeedu/edu/student/assignmentPage";
    }

    // @RequestMapping("education/classroom/evaluationPage")
    // public String evaluationPage(
    //     Model model,
    //     @RequestParam("lectureId") int lectureId,
    //     @RequestParam("studentId") int studentId
    // ) {

    // }
}

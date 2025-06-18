package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduInstructorServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent/instructor")
public class EduInstructorController {

    @Autowired
    private LeEduInstructorServiceImpl leEduInstructorServiceImpl;

    // 공통 분반 정보 세팅 메서드
    private void setCommonModelAttributes(int sectionId, Model model) {
        LeLectureSectionDto sectionDto = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        model.addAttribute("section", sectionDto);

        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);
        model.addAttribute("timeList", timeList);

        LeLectureDto lectureDto = leEduInstructorServiceImpl.getLectureById(sectionDto.getLectureId());
        model.addAttribute("lecture", lectureDto);

        model.addAttribute("studentCount", leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId));
    }

    @RequestMapping("myLecturePage")
    public String myLecturePage(HttpSession session, Model model) {
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        LeLecturerDto leLecturerDto = leEduInstructorServiceImpl.getLecturerByExRelationId(exRelationDto.getId());
        model.addAttribute("lecturerId", leLecturerDto.getId());
        return "lifeedu/edu/instructor/myLecturePage";
    }

    @GetMapping("/sectionDetail")
    public String getSectionDetail(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/notice";
    }

    @RequestMapping("attendence")
    public String attendence(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        // 추가로 학생 리스트만 넣기
        List<LeStudentDto> studentList = leEduInstructorServiceImpl.getStudentListBySectionId(sectionId);
        model.addAttribute("studentList", studentList);
        return "lifeedu/edu/instructor/attendence";
    }

    @RequestMapping("testPage")
    public String testPage(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/testPage";
    }

    @RequestMapping("registerAssignmentPage")
    public String registerAssignmentPage(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/registerAssignmentPage";
    }

    @RequestMapping("registerScore")
    public String registerScore(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/registerScore";
    }

    @RequestMapping("gradeAssignment")
    public String gradeAssignment(
        @RequestParam("sectionId") int sectionId,
        @RequestParam("assignmentId") int assignmentId,
        Model model
    ) {
        model.addAttribute("assignment", leEduInstructorServiceImpl.getAssignmentById(assignmentId));
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/gradeAssignment";
    }

    @GetMapping("survey")
    public String lectureEvaluationPage(@RequestParam("sectionId") int sectionId, Model model) {
        int lectureId = leEduInstructorServiceImpl.getLectureBySectionId(sectionId).getId();
        List<LeLectureEvaluationQuestionDto> questionList = leEduInstructorServiceImpl.getLectureEvaluationByLectureId(lectureId);
        model.addAttribute("questionList", questionList);
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/survey";
    }
}

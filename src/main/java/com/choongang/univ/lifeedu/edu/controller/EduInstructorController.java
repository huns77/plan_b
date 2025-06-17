package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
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

    @RequestMapping("myLecturePage")
    public String myLecturePage(
        HttpSession session,
        Model model
    ) {
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            // 로그인 정보가 없을 경우 로그인 페이지로 리다이렉트
            return "redirect:/portal/exRelationLoginPage";
        }

        LeLecturerDto leLecturerDto = leEduInstructorServiceImpl.getLecturerByExRelationId(exRelationDto.getId());
        model.addAttribute("lecturerId", leLecturerDto.getId());
        return "lifeedu/edu/instructor/myLecturePage";
    }

    @GetMapping("/sectionDetail")
    public String getSectionDetail(@RequestParam("sectionId") int sectionId, Model model) {

        // 분반 정보 조회
        LeLectureSectionDto sectionDto = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        model.addAttribute("section", sectionDto);

        // 시간 정보 조회
        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);
        model.addAttribute("timeList", timeList);

        // 강의 정보
        LeLectureDto lectureDto = leEduInstructorServiceImpl.getLectureById(sectionDto.getLectureId());
        model.addAttribute("lecture", lectureDto);

        // 총원
        model.addAttribute("studentCount", leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId));

        return "lifeedu/edu/instructor/notice";
    }

    @RequestMapping("attendence")
    public String attendence(
        @RequestParam("sectionId") int sectionId, 
        Model model
    ) {

        // 분반 정보 조회
        LeLectureSectionDto sectionDto = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        model.addAttribute("section", sectionDto);

        // 시간 정보 조회
        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);
        model.addAttribute("timeList", timeList);

        // 강의 정보
        LeLectureDto lectureDto = leEduInstructorServiceImpl.getLectureById(sectionDto.getLectureId());
        model.addAttribute("lecture", lectureDto);

        // 총원
        model.addAttribute("studentCount", leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId));

        // 학생 정보
        List<LeStudentDto> studentList = leEduInstructorServiceImpl.getStudentListBySectionId(sectionId);
        model.addAttribute("studentList", studentList);

        return "lifeedu/edu/instructor/attendence";
    }

    @RequestMapping("testPage")
    public String testPage(
        @RequestParam("sectionId") int sectionId, 
        Model model
    ) {
        // 분반 정보 조회
        LeLectureSectionDto sectionDto = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        model.addAttribute("section", sectionDto);

        // 시간 정보 조회
        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);
        model.addAttribute("timeList", timeList);

        // 강의 정보
        LeLectureDto lectureDto = leEduInstructorServiceImpl.getLectureById(sectionDto.getLectureId());
        model.addAttribute("lecture", lectureDto);

        // 총원
        model.addAttribute("studentCount", leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId));

        return "lifeedu/edu/instructor/testPage";
    }
}

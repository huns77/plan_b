package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.service.LeEduStudentServiceImpl;


@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class EduController {

    @Autowired
    private LeEduStudentServiceImpl leEduStudentService;

    @RequestMapping("education")
    public String education(
        Model model,
        @RequestParam("id") int id) {

            Map<String, Object> enrollmentCountData = leEduStudentService.getEnrollmentCountData(id);
            
            model.addAttribute("enrollmentCountData", enrollmentCountData);

        return "lifeedu/edu/mainPage"; 
    }

    // @RequestMapping("lectureHome")
    // public String lectureHome(@RequestParam("enrolmentId") int enrolmentId) {
    //     return "lifeedu/edu/lectureHome";
    // }

    @RequestMapping("courseApply")
    public String courseApply(
        Model model,
        @RequestParam("studentId") int studentId) {

            List<Map<String, Object>> lectureApplyData = leEduStudentService.getLectureApplyList();

            model.addAttribute("lectureApplyData", lectureApplyData);
        return "lifeedu/edu/courseApply";
    }

    @RequestMapping("education/classroom")
    public String classroom(
        Model model,
        @RequestParam("studentId") int studentId,
        @RequestParam("enrollmentId") int enrollmentId
        ) {
            Map<String, Object> classroomData = leEduStudentService.getClassRoomData(enrollmentId);

            model.addAttribute("classroomData", classroomData);

        return "lifeedu/edu/classroom";
    }

    @RequestMapping("education/management")
    public String management(
        @RequestParam("studentId") int studentId) {
        return "lifeedu/edu/management";
    }

    
    
}

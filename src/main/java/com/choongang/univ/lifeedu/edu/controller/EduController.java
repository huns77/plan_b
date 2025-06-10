package com.choongang.univ.lifeedu.edu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @RequestMapping("lectureHome")
    public String lectureHome(@RequestParam("enrolmentId") int enrolmentId) {
        return "lifeedu/edu/lectureHome";
    }

    @RequestMapping("courseApply")
    public String courseApply(@RequestParam("studentId") int studentId) {
        return "lifeedu/edu/courseApply";
    }
    
}

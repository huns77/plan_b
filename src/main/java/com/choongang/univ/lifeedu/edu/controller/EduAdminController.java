package com.choongang.univ.lifeedu.edu.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Controller
@RequestMapping("exRelation/lifeEduStudent/admin")
public class EduAdminController {

    @RequestMapping("registerLecture")
    public String registerLecture(Model model) {
        model.addAttribute("student", new LeStudentDto());
        return "lifeedu/edu/admin/registerLecture";
    }

    @GetMapping("registerStudent")
    public String showRegisterStudentForm(Model model) {
        model.addAttribute("student", new LeStudentDto());
        return "lifeedu/edu/admin/registerStudent";
    }

    @GetMapping("registerInstructor")
    public String registerInstructor(Model model) {
        model.addAttribute("lecturer", new LeLecturerDto());
        return "lifeedu/edu/admin/registerInstructor";
    }

    @RequestMapping("registerLectureEvaluation")
    public String registerLectureEvaluation() {
        return "lifeedu/edu/admin/registerLectureEvaluation";
    }

}

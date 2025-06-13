package com.choongang.univ.internship.seminar.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("internship/seminar/student")
public class SeminarStudentController {

    @RequestMapping("seminarListStudent")
    public String seminarListStudent(){
        return "internship/seminar/student/seminarListStudent";
    }
}

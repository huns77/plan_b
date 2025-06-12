package com.choongang.univ.internship.isp.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("internship/isp/student")
@Controller
public class StudentController {

    @RequestMapping("student")
    public String student(){
        return "internship/isp/student/student";
    }



}

package com.choongang.univ.internship.isp.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class StudentController {

    @RequestMapping("internshipApplication")
    public String internshipApplication(HttpSession session){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            return "/portal/auth/login/studentLoginPage";
        }
        
        return "/internship/isp/student/internshipApplication";
    }



}

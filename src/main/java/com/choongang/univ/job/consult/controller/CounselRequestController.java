package com.choongang.univ.job.consult.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult")
public class CounselRequestController {

    @RequestMapping("consultRequest")
    public String consultRequest(){
        return "job/consult/consultRequest";
    }

    @RequestMapping("consultRequestForm")
    public String consultRequestForm(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        System.out.println(studentDto);
        if(studentDto != null){
            model.addAttribute("student", studentDto);
            return "job/consult/consultRequestForm";
        }else{
            return "portal/studentLoginPage";
        }
    }

    @RequestMapping("consultRequestComplete")
    public String consultRequestComplete(){
        return "job/consult/consultRequestComplete";
    }
}

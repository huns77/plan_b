package com.choongang.univ.internship.isp.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
@Controller
@ControllerAdvice
public class GlobalModelAdvice {

    @ModelAttribute
    public void setLoginInfos(Model model, HttpSession session) {
        ExRelationDto exRelation = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelation != null) {
            model.addAttribute("exRelationLoginInfo", exRelation);
        }

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (admin != null) {
            model.addAttribute("adminLoginInfo", admin);
        }

        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (student != null) {
            model.addAttribute("studentLoginInfo", student);
        }

        ProfessorDto prof = (ProfessorDto) session.getAttribute("profLoginInfo");
        if (prof != null) {
            model.addAttribute("profLoginInfo", prof);
        }
    }

    @RequestMapping("/internship2")

    public String internshipStudentPage() {
        return "internship/internshipStudentPage2";
    }
}

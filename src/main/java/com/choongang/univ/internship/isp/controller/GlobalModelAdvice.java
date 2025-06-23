package com.choongang.univ.internship.isp.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@ControllerAdvice
public class GlobalModelAdvice {

    @ModelAttribute("exRelationLoginInfo")
    public ExRelationDto exRelationLoginInfo(HttpSession session){
        return (ExRelationDto) session.getAttribute("exRelationLoginInfo");
    }

    @ModelAttribute("adminLoginInfo")
    public AdministrationDto adminLoginInfo(HttpSession session){
        //  System.out.println("[GlobalAdvice] 세션 adminLoginInfo = " + session.getAttribute("adminLoginInfo"));
        return (AdministrationDto)session.getAttribute("adminLoginInfo");
    }

    @ModelAttribute("studentLoginInfo")
    public StudentDto studentLoginInfo(HttpSession session){
        return (StudentDto)session.getAttribute("studentLoginInfo");
    }

    @ModelAttribute("profLoginInfo")
    public ProfessorDto profLoginInfo(HttpSession session){
        return (ProfessorDto)session.getAttribute("profLoginInfo");
    }

}

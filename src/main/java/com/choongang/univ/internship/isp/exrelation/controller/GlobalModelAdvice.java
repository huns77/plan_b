package com.choongang.univ.internship.isp.exrelation.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@ControllerAdvice
public class GlobalModelAdvice {

    @ModelAttribute("exRelationLoginInfo")
    public ExRelationDto exRelationLoginInfo(HttpSession session){
        return (ExRelationDto) session.getAttribute("exRelationLoginInfo");
    }
}

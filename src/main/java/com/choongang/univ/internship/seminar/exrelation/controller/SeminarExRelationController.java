package com.choongang.univ.internship.seminar.exrelation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/seminar/exrelation")
public class SeminarExRelationController {
    @RequestMapping("seminarList")
    public String seminarList(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(exRelationDto != null){
            return "internship/seminar/exrelation/seminarList";
        }
        else{
            return "redirect:/portal/exRelationLoginPage";
        }

    }

    @RequestMapping("seminarRegister")
    public String seminarRegister(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(exRelationDto != null){
            return "internship/seminar/exrelation/seminarRegister";
        }
        else {
            return "redirect:/portal/exRelationLoginPage";
        }
    }

    @RequestMapping("seminarUpdate")
    public String seminarUpdate(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(exRelationDto != null){
            return "internship/seminar/exrelation/seminarUpdate";
        }
        else {
            return "redirect:/portal/exRelationLoginPage";
        }
    }
    @RequestMapping("seminarReviewList")
    public String seminarReviewList(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(exRelationDto != null){
            return "internship/seminar/exrelation/seminarReviewList";
        }
        else {
            return "redirect:/portal/exRelationLoginPage";
        }
    }
    @RequestMapping("seminarRequestStatus")
    public String seminarRequestStatus(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(exRelationDto != null){
            return "internship/seminar/exrelation/seminarRequestStatus";
        }
        else {
            return "redirect:/portal/exRelationLoginPage";
        }
    }
}

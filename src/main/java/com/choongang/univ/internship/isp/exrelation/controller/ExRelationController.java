package com.choongang.univ.internship.isp.exrelation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;

@RequestMapping("internship/isp/exrelation")
@Controller
public class ExRelationController {
    @Autowired
    private ExRelationServiceImpl exRelationService;

    // ////////////// 페이지 이동 ///////////////////
    @RequestMapping("internshipRegister")
    public String internshipRegister(){
        return "internship/isp/exrelation/internshipRegister";
    }

    @RequestMapping("registerInfoPage")
    public String registerInfoPage(HttpSession session, Model model, @RequestParam("id") int id){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        model.addAttribute("exRelationInfo", exRelationDto);
        
        return "internship/isp/exrelation/registerInfoPage?id=" + exRelationDto.getAccountName();
    }

    @RequestMapping("internshipManagement")
    public String internshipManagement(){
        return "internship/isp/exrelation/internshipManagement";
    }

    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(){
        return "internship/isp/exrelation/detailInternshipInfo";
    }


    // //////////////////// 프로세스 /////////////////////////

    @RequestMapping("registerInfoProcess")
    public String registerInfoProcess(@ModelAttribute InternshipExRelationDto internshipExRelationDto){
        exRelationService.registerExRelationInfo(internshipExRelationDto);
        return "redirect:/internship/isp/exrelation/registerInfoPage";
    }



}

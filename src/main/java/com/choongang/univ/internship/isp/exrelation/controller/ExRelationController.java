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
    public String internshipRegister(HttpSession session){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "/portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        return "internship/isp/exrelation/internshipRegister";
    }

    @RequestMapping("registerInfoPage")
    public String registerInfoPage(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "/portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        if (internshipExRelationDto == null) {
            return "internship/isp/exrelation/registerInfoPage";  // 정보가 아직 등록되지 않은 경우
        } else {
            return "redirect:/internship/isp/exrelation/myInfoPage?id=" + exRelationDto.getId();
        }
    }

    @RequestMapping("myInfoPage")
    public String myInfoPage(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "/portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        return "internship/isp/exrelation/myInfoPage";
    }


    @RequestMapping("internshipManagement")
    public String internshipManagement(){
        return "internship/isp/exrelation/internshipManagement";
    }

    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(){
        return "internship/isp/exrelation/detailInternshipInfo";
    }

    // 정보 수정 페이지 이동
    @RequestMapping("updateInfoPage")
    public String updateInfoPage(HttpSession session, Model model){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "/portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        return "internship/isp/exrelation/updateInfoPage";
    }


    // //////////////////// 프로세스 /////////////////////////

    // 정보 등록
    @RequestMapping("registerInfoProcess")
    public String registerInfoProcess(@ModelAttribute InternshipExRelationDto internshipExRelationDto){
        exRelationService.registerExRelationInfo(internshipExRelationDto);
        return "redirect:/internship/isp/exrelation/registerInfoPage";
    }

    // 정보 수정
    @RequestMapping("updateInfoProcess")
    public String updateInfoProcess(HttpSession session, @ModelAttribute InternshipExRelationDto internshipExRelationDto){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        exRelationService.updateMyExRelationInfo(internshipExRelationDto);
        return "redirect:/internship/isp/exrelation/myInfoPage?id=" + exRelationDto.getId();
    }



}

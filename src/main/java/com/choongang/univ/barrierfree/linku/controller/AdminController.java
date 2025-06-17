package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin/barrierFree")
public class AdminController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuStudentManagement")
    public String linkuStudentManagement(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierFree/linku/admin/linkuStudentManagement";
    }

    @RequestMapping("linkuNoticeRegistration")
    public String linkuNoticeRegistration(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierFree/linku/admin/linkuNoticeRegistration";
    }

    @RequestMapping("linkuNoticeRegistrationProcess")
    public String linkuNoticeRegistrationProcess(HttpSession session, LinkuNoticeDto noticeDto) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        // 관리자 ID 세팅
        noticeDto.setAdminId(administrationDto.getId());

        linkuService.registerLinkuNotice(noticeDto);

        return "redirect:/admin/barrierFree";
    }

    @RequestMapping("linkuProgramRegistration")
    public String linkuProgramRegistration(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierFree/linku/admin/linkuProgramRegistration";
    }

}

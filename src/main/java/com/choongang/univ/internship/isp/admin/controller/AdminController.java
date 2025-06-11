package com.choongang.univ.internship.isp.admin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/admin")
@Controller("ispAdminController")
public class AdminController {

    @RequestMapping("exRelationManagement")
    public String exRelationManagement(HttpSession session){

        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");

        if (administrationDto == null) {
            return "/portal/auth/login/adminLoginPage";  // 세션에 로그인 정보 없음
        }

        return "internship/isp/admin/exRelationManagement";
    }

}

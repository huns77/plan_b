package com.choongang.univ.internship.isp.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.isp.admin.service.IspAdminServiceImpl;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/admin")
@Controller
public class IspAdminController {
    @Autowired
    public IspAdminServiceImpl ispAdminService;

    @RequestMapping("exRelationManagement")
    public String exRelationManagement(HttpSession session, Model model){

        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");

        if (administrationDto == null) {
            return "/portal/auth/login/adminLoginPage";  // 세션에 로그인 정보 없음
        }

        List<InternshipExRelationDto> list = ispAdminService.getExRelationInfoList();
        model.addAttribute("exRelationInfoList", list);

        return "internship/isp/admin/exRelationManagement";
    }

}

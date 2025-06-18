package com.choongang.univ.lifeedu.funding.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.AdministrationDto;


import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent/admin")
public class LeFundingAdminController {

    @Autowired
    private LeFundingService leFundingService;
   

    @RequestMapping("funding")
    public String adminFunding(HttpSession session, Model model) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("AdministrationLoginInfo");

        if (administrationDto == null) {
            return "portal/auth/login/adminLoginPage";
        }

        return "/lifeedu/admin/lifeEduAdminPage";
        
    }
}

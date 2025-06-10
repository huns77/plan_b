package com.choongang.univ.internship.counsel.administrator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/internship/counsel")
public class AdministratorController {
    @RequestMapping("consultationSchedulePage")
    public String consultationSchedulePage() {
        return "internship/counsel/administrator/consultationSchedulePage";
    }
}

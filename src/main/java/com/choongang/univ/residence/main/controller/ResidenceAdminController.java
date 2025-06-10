package com.choongang.univ.residence.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("residence")
public class ResidenceAdminController {
    @RequestMapping("admin/mainPage")
    public String mainPage() {
        return "residence/residenceAdminPage";
    }
}

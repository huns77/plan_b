package com.choongang.univ.residence.convenience.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/residence/convenience")
public class ResidenceConvenienceAdminController {

    @RequestMapping("residenceConvenienceAdminPage")
    public String residenceConvenienceAdminPage() {
        return "residence/convenience/residenceConvenienceAdminPage";
    }
    
    @RequestMapping("residenceConvenienceUserPage1")
    public String residenceConvenienceUserPage1() {
        return "residence/convenience/residenceConvenienceUserPage1";
    }
}

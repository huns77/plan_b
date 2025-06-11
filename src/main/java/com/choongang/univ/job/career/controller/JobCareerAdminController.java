package com.choongang.univ.job.career.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/admin/externalcompany")
public class JobCareerAdminController {


    @RequestMapping("registerCompany")
    public String registerCompany() {
        return "job/admin/externalcompany/registerCompany";
    }
}

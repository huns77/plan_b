package com.choongang.univ.job.career.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/career/company")
public class JobCareerCompanyController {

    @RequestMapping("companyLoginPage")
    public String companyLoginPage() {
        return "job/career/company/companyLoginPage";
    }


    @RequestMapping("companyMainPage")
    public String companyMainPage() {
        return "job/career/company/companyMainPage";
    }
}

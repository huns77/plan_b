package com.choongang.univ.job.career.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/career")
public class JobCareerCompanyController {

    @RequestMapping("companyMainPage")
    public String companyMainPage() {
        return "job/career/companyMainPage";
    }
}

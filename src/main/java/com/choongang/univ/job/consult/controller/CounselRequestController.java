package com.choongang.univ.job.consult.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/consult")
public class CounselRequestController {

    @RequestMapping("companyMainPage")
    public String companyMainPage(){
        return "job/career/companyMainPage";
    }
}

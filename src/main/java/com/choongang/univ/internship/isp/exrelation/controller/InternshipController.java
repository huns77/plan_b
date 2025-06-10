package com.choongang.univ.internship.isp.exrelation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("internship/isp/exrelation")
@Controller
public class InternshipController {

    @RequestMapping("internshipRegister")
    public String internshipRegister(){
        return "internship/isp/exrelation/internshipRegister";
    }

    @RequestMapping("registerInfoPage")
    public String registerInfoPage(){
        return "internship/isp/exrelation/registerInfoPage";
    }


}

package com.choongang.univ.job.career.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/admin/externalcompany")
public class JobCareerAdminController {


    @RequestMapping("registerCompanyPage")
    public String registerCompanyPage() {
        return "job/admin/externalcompany/registerCompanyPage";
    }

    // @RequestMapping("registerCompanyProcess")
    // public String registerCompany(@ModelAttribute JobCareerExternalCompanyDto params) {
    //     return "redirect:/job/admin/externalcompany/externalCompanyList";
    // }


}

package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/reserve/admin")
public class JobReserveAdminController {

    @RequestMapping("registerPage")
    public String resgisterPage(){
        return "job/reserve/admin/registerPage";
    }



}

package com.choongang.univ.job.consult.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/admin")
public class CounselAdminController {
    
    @RequestMapping("consultList")
    public String consultList(){
        return "job/admin/consultList";
    }
}

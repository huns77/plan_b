package com.choongang.univ.job.center.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/center")
public class JobCenterStudentController {

    @RequestMapping("jobStudentCenterIntro")
    public String jobStudentCenterIntro() {
        return "job/center/jobStudentCenterIntro";
    }

}

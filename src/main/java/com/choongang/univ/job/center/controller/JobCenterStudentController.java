package com.choongang.univ.job.center.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("job/center")
public class JobCenterStudentController {

    @RequestMapping("jobStudentCenterIntro")
    public String jobStudentCenterIntro(Model model) {
        model.addAttribute("currentMenu", "jobStudentCenterIntro");
        return "job/center/jobStudentCenterIntro";
    }

}

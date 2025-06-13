package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("exRelation/lifeEduStudent/instructor")
public class EduInstructorController {

    @RequestMapping("mainPage")
    public String mainPage() {
        return "lifeedu/edu/instructor/mainPage";
    }
}

package com.choongang.univ.internship.group.recruit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("internship/group/recruit")
@Controller
public class RecruitController {

    @RequestMapping("createRecruitArticle")
    public String createRecruitArticle() {
        return "internship/group/recruit/createRecruitArticle";
    }

}

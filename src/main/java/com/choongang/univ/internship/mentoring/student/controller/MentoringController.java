package com.choongang.univ.internship.mentoring.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("internship/mentoring/student")
public class MentoringController {

    @RequestMapping("writingMentoringInfo")
    public String writingMentoringInfo(){

        return "internship/mentoring/writingMentoringInfo";
    }

    @RequestMapping("writingArticle")
    public String writingArticle(){

        return "internship/mentoring/writingArticle";
    }

    @RequestMapping("findMentorListPage")
    public String findMentorListPage(){

        return "internship/mentoring/findMentorListPage";
    }

    @RequestMapping("findMenteeListPage")
    public String findMenteeListPage(){

        return "internship/mentoring/findMenteeListPage";
    }

    
}

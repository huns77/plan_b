package com.choongang.univ.internship.mentoring.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("internship/mentoring/student")
public class MentoringController {

    @RequestMapping("writingMentoringInfo")
    public String writingMentoringInfo(){

        return "internship/mentoring/writingMentoringInfo";
    }

    @RequestMapping("writeFindMentorArticle")
    public String writeFindMentorArticle(){

        return "internship/mentoring/writeFindMentorArticle";
    }

    @RequestMapping("writeFindMenteeArticle")
    public String writeFindMenteeArticle(){

        return "internship/mentoring/writeFindMenteeArticle";
    }

    @RequestMapping("writingArticleProcess")
    public String writingArticleProcess(
        // HttpSession session, 
        // @ModelAttribute InternshipMentoringDto params
    ){

        // session.getAttribute("sessionUserInfo");

        // if(writerType == "mentor"/* 1번이면 '멘토 구하는 글'에서 글쓰기를 누른 경우 */){
        //     return "redirect:/internship/mentoring/findMentorListPage";
        // } else { // 2번인 경우 
        //     return "redirect:/internship/mentoring/findMenteeListPage";
        // }

        return null;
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

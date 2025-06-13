package com.choongang.univ.internship.mentoring.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.student.service.MentoringService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("internship/mentoring/student")
public class MentoringController {
    
    @Autowired
    private MentoringService mentoringService;

    @RequestMapping("writeMentoringInfoPage")
    public String writingMentoringInfo(){   

        return "internship/mentoring/writeMentoringInfoPage";
    }

    @RequestMapping("writeMentoringInfoProcess")
    public String writingMentoringInfoProcess(){  
        
        

        return "redirect:/internship/mentoring/findMentorListPage";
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
        HttpSession session, InternshipMentoringDto params
    ){

        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("sessionStudentInfo");

        params.setMentoringInfoId(sessionStudentDto.getId());

        mentoringService.writeArticle(params);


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

package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCategoryDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku/")
public class WriteArticleController {
    
    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuWriteArticlePage")
    public String linkuWriteArticlePage(Model model) {
        
        

        return "barrierFree/linku/linkuWriteArticlePage";
    }

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(HttpSession session, @ModelAttribute LinkuArticleDto params) {
        //세션에서 로그인된 사용자 정보를 가져옴.
        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
        
        //작성된 글의 userId를 로그인된 사용자 ID로 설정.
        params.setLinkuStudentId(sessionStudentDto.getId());
        linkuService.writeArticle(params);
        return "redirect:/barrierFree/linku/linkuMainBoardPage";
    }

}

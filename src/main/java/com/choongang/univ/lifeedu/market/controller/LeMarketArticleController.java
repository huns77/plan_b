package com.choongang.univ.lifeedu.market.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.service.LeMarketArticleService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;



@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeMarketArticleController {

    @Autowired
    private LeMarketArticleService articleService;

    // 일반게시글
        // 공지 게시판 보여주기
    @RequestMapping("market")
    public String market(Model model){
        
        List<Map<String, Object>> articleList = articleService.getArticleList();
        for(Map<String,Object> xxx:articleList){
            System.out.println(xxx);
            System.out.println(xxx.get("LeMarketArticleDto"));
        }
        model.addAttribute("articleList",articleList);

        return "lifeedu/market/noticeMainPage";
    }
        // 상세페이지
    @RequestMapping("readArticlePage")
    public String readArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/readArticlePage";
    }


    @RequestMapping("writeArticlePage")
    public String writeArticlePage(){
        return "lifeedu/market/writeArticlePage";
    }

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(HttpSession session, @ModelAttribute LeMarketArticleDto params){
        LeStudentDto sessionStudentDto = (LeStudentDto)session.getAttribute("sessionUserInfo");
        params.setStudentId(sessionStudentDto.getId());

        return "redirect:/lifeedu/market/noticeMainPage";
    }




    // 일반게시글 댓글

    // 사진첨부

}

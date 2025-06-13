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
import com.choongang.univ.lifeedu.market.service.LeMarketNoticeArticleService;

import jakarta.servlet.http.HttpSession;




@Controller
@RequestMapping("exRelation/lifeEduStudent/market/notice")
public class LeMarketNoticeController {

    @Autowired
    private LeMarketNoticeArticleService articleService;

    // 일반게시글
    // 게시판 카데고리별 보여주기
    @RequestMapping("mainPage")
    public String market(Model model) {
        List<Map<String, Object>> articleList = articleService.getArticleList();

        model.addAttribute("articleList", articleList);

        return "lifeEdu/market/noticeMainPage";
    }

    @RequestMapping("")
    public String notice(Model model) {
        List<Map<String, Object>> articleList = articleService.getArticleList();

        model.addAttribute("articleList", articleList);

        return "lifeEdu/market/noticeMainPage";
    }

        // 상세페이지
    @RequestMapping("readArticlePage")
    public String readArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/readNoticePage";
    }


    @RequestMapping("writeArticlePage")
    public String writeArticlePage(){
        return "lifeedu/market/writeNoticePage";
    }

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(HttpSession session, @ModelAttribute LeMarketArticleDto params){
        LeStudentDto sessionStudentDto = (LeStudentDto)session.getAttribute("sessionUserInfo");
        params.setStudentId(sessionStudentDto.getId());

        return "redirect:/lifeedu/market/notice";
    }

    // 공지게시글 수정,삭제
    @RequestMapping("updateNoticePage")
    public String updateArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/notice/updateNoticePage";
    }

    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(@ModelAttribute LeMarketArticleDto params){
        articleService.updateArticle(params);
        return "redirect:/lifeedu/market/notice/readNoticePage?id="+params.getId();
    }

    @RequestMapping("deleteNoticeProcess")
    public String deleteNoticeProcess(@RequestParam("id") int id){
        articleService.deleteArticle(id);
        return "redirect:/lifeedu/market/notice";
    }

    


    // 일반게시글 댓글

    // 사진첨부

}

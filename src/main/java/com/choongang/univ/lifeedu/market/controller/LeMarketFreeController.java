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
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.service.LeMarketFreeArticleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent/market/free")
public class LeMarketFreeController {

    @Autowired
    private LeMarketFreeArticleService articleService;

    // 자유게시판
    // 게시판 카데고리별 보여주기
    @RequestMapping("mainPage")
    public String market(Model model) {
        List<Map<String, Object>> articleList = articleService.getArticleList();

        model.addAttribute("articleList", articleList);

        return "lifeedu/market/freeMainPage";
    }

    @RequestMapping("")
    public String free(Model model) {
        List<Map<String, Object>> articleList = articleService.getArticleList();

        model.addAttribute("articleList", articleList);

        return "lifeedu/market/freeMainPage";
    }

        // 상세페이지
    @RequestMapping("readArticlePage")
    public String readArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        List<Map<String, Object>> commentList = articleService.getCommentList(id);
        model.addAttribute("commentList", commentList);

        return "lifeedu/market/readFreePage";
    }

    @RequestMapping("writeArticlePage")
    public String writeArticlePage(){
        return "lifeedu/market/writeFreePage";
    }

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(HttpSession session, Model model, @ModelAttribute LeMarketArticleDto params){
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        return "redirect:/exRelation/lifeEduStudent/market/free";
    }

    // 공지게시글 수정,삭제
    @RequestMapping("updateFreePage")
    public String updateArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/updateFreePage";
    }

    @RequestMapping("updateFreeProcess")
    public String updateFreeProcess(@ModelAttribute LeMarketArticleDto params){
        articleService.updateArticle(params);
        return "redirect:/exRelation/lifeEduStudent/market/readFreePage?id="+params.getId();
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id){
        articleService.deleteArticle(id);
        return "redirect:/exRelation/lifeEduStudent/market/free";
    }



    // 일반게시글 댓글
    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session, Model model, @ModelAttribute LeMarketCommentDto params){
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("LeStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto",sessionLeStudentDto);
        
        return "redirect:/exRelation/lifeEduStudent/market/readNoticePage?id="+params.getArticleId();
    }
    
    @RequestMapping("deleteCommentProcess")
    public String deleteComment(@RequestParam("id") int id){
        LeMarketCommentDto leMarketCommentDto = articleService.findCommentById(id);
        articleService.deleteCommentById(id);
        return "redirect:/exRelation/lifeEduStudent/market/readFreePage?id="+leMarketCommentDto.getArticleId();    
    }

    @RequestMapping("updateCommentPage")
    public String updateCommentPage(Model model, @RequestParam("id") int id){
        
        Map<String, Object> commentData = articleService.getComment(id);
        model.addAttribute("commentData", commentData);

        return "lifeedu/market/updateCommentPage";
    }

    @RequestMapping("updateCommentProcess")
    public String updateCommentProcess(@ModelAttribute LeMarketCommentDto params){
        articleService.updateCommentById(params);
        LeMarketCommentDto commentDto = articleService.findCommentById(params.getId());
        
        return "redirect:/exRelation/lifeEduStudent/market/readFreePage?id="+commentDto.getArticleId();
    }


}

package com.choongang.univ.lifeedu.market.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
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

        return "lifeedu/market/noticeMainPage";
    }

    @RequestMapping("")
    public String notice(Model model) {
        List<Map<String, Object>> articleList = articleService.getArticleList();

        model.addAttribute("articleList", articleList);

        return "lifeedu/market/noticeMainPage";
    }

        // 상세페이지
    @RequestMapping("readArticlePage")
    public String readArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        List<Map<String, Object>> commentList = articleService.getCommentList(id);
        model.addAttribute("commentList", commentList);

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

        return "lifeedu/market/updateNoticePage";
    }

    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(@ModelAttribute LeMarketArticleDto params){
        articleService.updateArticle(params);
        return "redirect:/lifeedu/market/readNoticePage?id="+params.getId();
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id){
        articleService.deleteArticle(id);
        return "redirect:/exRelation/lifeEduStudent/market/notice";
    }



    // 일반게시글 댓글
    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session, @ModelAttribute LeMarketCommentDto params){
        LeStudentDto sessionStudentDto = (LeStudentDto)session.getAttribute("sessionUserInfo");
        params.setStudentId(sessionStudentDto.getId());

        articleService.writeComment(params);
        
        return "redirect:/lifeedu/market/readNoticePage?id="+params.getArticleId();
    }
    
    @RequestMapping("deleteCommentProcess")
    public String deleteComment(@RequestParam("id") int id){
        LeMarketCommentDto leMarketCommentDto = articleService.findCommentById(id);
        articleService.deleteCommentById(id);
        return "redirect:/lifeedu/market/readNoticePage?id="+leMarketCommentDto.getArticleId();
    }

    @RequestMapping("updateCommentPage")
    public String updateCommentPage(Model model, @RequestParam("id") int id){
        
        Map<String, Object> commentData = articleService.getComment(id);
        // model.addAttribute("commentData", commentData);
        model.addAttribute("leStudentDto", commentData.get("leStudentDto"));
        model.addAttribute("leMarketCommentDto", commentData.get("leMarketCommentDto"));
        model.addAttribute("leMarketArticleDto", commentData.get("leMarketArticleDto"));

        return "lifeedu/market/updateCommentPage";
    }

    @RequestMapping("updateCommentProcess")
    public String updateCommentProcess(@ModelAttribute LeMarketCommentDto params){
        articleService.updateCommentById(params);
        LeMarketCommentDto commentDto = articleService.findCommentById(params.getId());
        
        return "redirect:/lifeedu/market/readNoticePage?id="+commentDto.getArticleId();
    }


        // 사진첨부

}

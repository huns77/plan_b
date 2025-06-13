package com.choongang.univ.lifeedu.market.admin.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeArticleDto;
import com.choongang.univ.lifeedu.market.service.LeMarketTradeArticleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/lifeEduStudent/market/trade")
public class AdminLeMarketTradeController {

    @Autowired
    private LeMarketTradeArticleService articleService;

    // 판매게시글
    @RequestMapping("")
    public String tradeMainPage(Model model) {

        List<Map<String, Object>> articleList = articleService.getArticleList();
        for(Map<String, Object> xxx: articleList){

        }
        model.addAttribute("articleList", articleList);

        return "lifeEdu/market/tradeMainPage";
    }

        // 상세페이지
    @RequestMapping("readTradeArticlePage")
    public String readTradeArticlePage(Model model, @RequestParam("id") int id){ 
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/readTradeArticlePage";
    }


    @RequestMapping("writeTradeArticlePage")
    public String writeTradeArticlePage(){
        return "lifeedu/market/writeTradeArticlePage";
    }

    @RequestMapping("writeTradeArticleProcess")
    public String writeTradeArticleProcess(HttpSession session, @ModelAttribute LeMarketTradeArticleDto params){
        LeStudentDto sessionStudentDto = (LeStudentDto)session.getAttribute("sessionUserInfo");
        params.setStudentId(sessionStudentDto.getId());

        articleService.createArticle(params);

        return "redirect:/lifeedu/market/TradeMainPage";
    }


        // 최신순
        // 가격 높은순
        // 가격 낮은순

    // 판매글 검색
        // 상품명
        // 내용
        // 판매중
        // 판매완료

    // 판매 사진첨부

    // 찜

        // 찜 목록

        // 찜 삭제

    
    // 쪽지

        // 쪽지삭제
}

package com.choongang.univ.lifeedu.market.controller;

import java.util.List;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeArticleDto;
import com.choongang.univ.lifeedu.market.service.LeMarketTradeArticleService;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Slf4j
@Controller
@RequestMapping("exRelation/lifeEduStudent/market/trade")
public class LeMarketTradeController {

    @Autowired
    private LeMarketTradeArticleService articleService;

    // 판매게시글
    @RequestMapping("")
    public String tradeMainPage(HttpSession session, Model model) {
       
        List<Map<String, Object>> articleList = articleService.getArticleList();
        
        // 승원님
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
    
//        System.out.println("exRelationDto: " + exRelationDto);

        LeStudentDto leStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");

//        System.out.println("leStudentDto: " + leStudentDto);
        log.info("leStudentDto: {}", leStudentDto);

        // for(Map<String, Object> xxx: articleList){

        // }
        model.addAttribute("articleList", articleList);

        model.addAttribute("leStudentDto", leStudentDto);

        return "lifeedu/market/tradeMainPage";
    }

        // 상세페이지
    @RequestMapping("readTradeArticlePage")
    public String readTradeArticlePage(HttpSession session, Model model, @RequestParam("id") int id){ 
        System.out.println("aaaaa");
        Map<String, Object> articleData = articleService.getArticle(id);
        System.out.println("aaaaa" + articleData);
        model.addAttribute("articleData", articleData);
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
         // ✅ 콘솔 출력
        if (sessionLeStudentDto!=null){
            System.out.println("✅ 세션 사용자 ID: " + sessionLeStudentDto);
            System.out.println("✅ 세션 사용자 이름: " + sessionLeStudentDto);
        } else {
            System.out.println("❌ 세션에 로그인 정보 없음 (null)");
        }

        return "lifeedu/market/readTradePage";
    }


    @RequestMapping("writeTradeArticlePage")
    public String writeTradeArticlePage(){
        return "lifeedu/market/writeTradePage";
    }

    @RequestMapping("writeTradeArticleProcess")
    public String writeTradeArticleProcess(HttpSession session, Model model, @ModelAttribute LeMarketTradeArticleDto params){
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);

        return "redirect:/lifeedu/market/TradeMainPage";
    }

    // 판매/구매 게시글 수정,삭제
    @RequestMapping("updateTradePage")
    public String updateArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/updateTradePage";
    }

    @RequestMapping("updateTradeProcess")
    public String updateTradeProcess(@ModelAttribute LeMarketTradeArticleDto params){
        articleService.updateArticle(params);
        return "redirect:/lifeedu/market/readTradePage?id="+params.getId();
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id){
        articleService.deleteArticle(id);
        return "redirect:/exRelation/lifeEduStudent/market/trade";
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

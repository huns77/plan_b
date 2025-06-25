package com.choongang.univ.lifeedu.market.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeImageDto;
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
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("exRelation/lifeEduStudent/market/trade")
public class LeMarketTradeController {

    @Autowired
    private LeMarketTradeArticleService articleService;
    @Autowired
    private LeMarketTradeArticleService leMarketTradeArticleService;

    // 판매게시글 목록
    @RequestMapping("")
    public String tradeMainPage(HttpSession session, Model model) {
       
        List<Map<String, Object>> articleList = articleService.getArticleList();
        model.addAttribute("articleList", articleList);


        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        LeStudentDto leStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");

        if(leStudentDto!=null){
            model.addAttribute("sessionLeStudentDto", leStudentDto);
        }

        return "lifeedu/market/tradeMainPage";
    }

        // 상세페이지
//    @RequestMapping("readTradeArticlePage")
//    public String readTradeArticlePage(HttpSession session, Model model, @RequestParam("id") int id){
//        Map<String, Object> articleData = articleService.getArticle(id);
//
//        model.addAttribute("articleData", articleData);
//
//        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
//        if(sessionLeStudentDto != null){
//            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
//        }
//
//        return "lifeedu/market/readTradePage";
//
//    }
//

    @RequestMapping("writeTradeArticlePage")
    public String writeTradeArticlePage(){
        return "lifeedu/market/writeTradePage";
    }

    @RequestMapping("writeTradeArticleProcess")
    public String writeTradeArticleProcess(HttpSession session, Model model,
                                           @ModelAttribute LeMarketTradeArticleDto params,
                                           @RequestParam("uploadFiles") List<MultipartFile> uploadFiles){

        List<LeMarketTradeImageDto> leMarketTradeImageDtoList = new ArrayList<>();

        try{
            if(uploadFiles != null){
                for(MultipartFile multipartFile : uploadFiles){
                    if(multipartFile.isEmpty()){
                        continue;
                    }
                    LeMarketTradeImageDto leMarketTradeImageDto = leMarketTradeArticleService.saveImage(multipartFile.getBytes(), multipartFile.getOriginalFilename());
                    leMarketTradeImageDtoList.add(leMarketTradeImageDto);
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        LeStudentDto leStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        if(leStudentDto!=null){
            model.addAttribute("sessionLeStudentDto", leStudentDto);
        }
        params.setStudentId(leStudentDto.getId());

//        d이거 풀어서 다시하기!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
//        leMarketTradeArticleService.createArticle(params);
//      model.addAttribute("sessionLeStudentDto", sessionLeStudentDto); ??????????

        return "redirect:/exRelation/lifeEduStudent/market/trade";
    }

    // 판매/구매 게시글 수정,삭제
//    @RequestMapping("updateTradePage")
//    public String updateArticlePage(Model model, @RequestParam("id") int id){
//        Map<String, Object> articleData = articleService.getArticle(id);
//        model.addAttribute("articleData", articleData);
//
//        return "lifeedu/market/updateTradePage";
//    }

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


    // 댓글
    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session, @ModelAttribute LeMarketCommentDto params){
        LeStudentDto leStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        params.setStudentId(leStudentDto.getId());

        leMarketTradeArticleService.writeComment(params);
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

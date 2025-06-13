package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingNewsService;
import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.ExRelationDto;
import jakarta.servlet.http.HttpSession;

@Controller
public class LeFundingNewsController {
    @Autowired
    private LeFundingNewsService fndingNewsService;
    @Autowired
    private LeFundingService fundingService;

    @GetMapping("/funding/{fundingId}/news/write")
    public String showNewsForm(@PathVariable int fundingId, HttpSession session, Model model) {
        ExRelationDto loginUser = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (loginUser == null) {
            return "redirect:/login";
        }

        LeFundingDto funding = fundingService.getFundingDetailById(fundingId);
        if (funding == null || funding.getStudentId() != loginUser.getId()) {
            model.addAttribute("error", "해당 펀딩의 작성자만 새소식을 작성할 수 있습니다.");
            return "redirect:/exRelation/lifeEduStudent/funding/fundingDetail/" + fundingId;
        }

        model.addAttribute("fundingId", fundingId);
        return "lifeedu/funding/newsForm";
    }

    

    // 특정 펀딩의 새소식 목록 조회
    @RequestMapping("/funding/{fundingId}/news")
    public String showFundingNewsList(@PathVariable int fundingId, Model model) {
        List<Map<String, Object>> newsList = fndingNewsService.getNewsListByFundingId(fundingId);
        model.addAttribute("newsList", newsList);
        model.addAttribute("fundingId", fundingId);
        return "lifeedu/funding/newsList";
    }
}
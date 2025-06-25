package com.choongang.univ.lifeedu.funding.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.funding.dto.LeFundingNewsDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingNewsService;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeFundingNewsController {

    @Autowired
    private LeFundingNewsService leFundingNewsService;

    @PostMapping("funding/news/insert")
    public String addNews(LeFundingNewsDto leFundingNewsDto){
        leFundingNewsService.addNews(leFundingNewsDto);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingNewsDto.getFundingId();
    }

    @RequestMapping("funding/news")
    public void deleteNewsById(int id){
        leFundingNewsService.deleteNewsById(id);
    }
}

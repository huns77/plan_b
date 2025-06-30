package com.choongang.univ.lifeedu.funding.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @PostMapping("/funding/news/update")
    public String updateNews(@ModelAttribute LeFundingNewsDto dto) {
        leFundingNewsService.updateNews(dto);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + dto.getFundingId();
    }

    @PostMapping("/funding/news/delete")
    public String deleteNews(@RequestParam("id") int id, @RequestParam("fundingId") int fundingId) {
        leFundingNewsService.deleteNewsById(id);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + fundingId;
    }
}

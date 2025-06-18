package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.funding.dto.LeFundingNewsDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingNewsService;

@RestController
@RequestMapping("/api/funding")
public class RestLeFundingNewsController {
    @Autowired
    private LeFundingNewsService fundingNewsService;

    @GetMapping("/{fundingId}/news")
    public List<Map<String, Object>> showFundingNewsList(@PathVariable int fundingId) {
        return fundingNewsService.getNewsListByFundingId(fundingId);
    }


    @PostMapping("/{fundingId}/news")
    public ResponseEntity<String> createFundingNews(@PathVariable int fundingId, @RequestBody LeFundingNewsDto newsDto) {
    newsDto.setFundingId(fundingId);
    fundingNewsService.addNews(newsDto);
    return ResponseEntity.ok("success");
    }
}
package com.choongang.univ.job.reserve.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;

@Controller
@RequestMapping("/api/job/reserve")
public class JobReserveAiController {


    // //ai 세미나 추천
    // @GetMapping("recommendRoom")
    // public Map<String, Object> recommendSeminar(@RequestParam("keyword")String keyword) {
    //     String aiText = openAiUtilService.recommendSeminar(keyword);


    //     String[] lines = aiText.split("[,\n]");
    //     List<String> keywordList = Arrays.stream(lines)
    //         .map(line -> line.replaceAll("[0-9.]", "").trim()) // 숫자, 점 제거
    //         .filter(line -> !line.isEmpty())
    //         .collect(Collectors.toList());
    //     // DB에서 추천 키워드로 세미나 3개 뽑기
    //     List<InternshipSeminarDto> recommendList = seminarListStudentService.selectRecommendSeminarByKeywords(keywordList);
    //     System.out.println("추천 키워드 리스트: " + keywordList);
    //     Map<String, Object> result = new HashMap<>();
    //     result.put("seminars", recommendList);
    //     result.put("totalCount", recommendList.size());
    //     return result;
    // }
    
    
}

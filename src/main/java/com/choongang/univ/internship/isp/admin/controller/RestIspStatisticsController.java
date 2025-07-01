package com.choongang.univ.internship.isp.admin.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.isp.admin.service.IspStatisticsServiceImpl;
import com.choongang.univ.internship.isp.admin.service.StatisticsOpenAiService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/internship/isp/admin")
public class RestIspStatisticsController {
    @Autowired
    private IspStatisticsServiceImpl ispStatisticsService;
    @Autowired
    private StatisticsOpenAiService statisticsOpenAiService;

    @GetMapping("/statistics/summary")
    public Map<String, Object> getStatisticsSummary() throws JsonProcessingException {
        Map<String, Object> allStats = new HashMap<>();

        allStats.put("totalRecruitCount", ispStatisticsService.getTotalRecruitCountEachExRelation());
        allStats.put("avgScore", ispStatisticsService.getAvgScore());
        allStats.put("majorRank", ispStatisticsService.getMajorRank());

        ObjectMapper mapper = new ObjectMapper();
        String jsonContent = mapper.writeValueAsString(allStats);

        String summary = statisticsOpenAiService.summarizeStatistics(jsonContent);

        Map<String, Object> result = new HashMap<>();
        result.put("summary", summary);
        return result;
    }


}

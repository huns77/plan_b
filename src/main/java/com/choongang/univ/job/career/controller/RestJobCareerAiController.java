package com.choongang.univ.job.career.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.service.JobCareerAiServiceImpl;


@RestController
@RequestMapping("api/job/ai")
public class RestJobCareerAiController {
    @Autowired
    private JobCareerAiServiceImpl jobCareerAiService;

    @RequestMapping("getResumeSummary")
    public Map<String, Object> getResumeSummary(@RequestParam("resumeId") int resumeId) {
        Map<String, Object> map = new HashMap<>();
        System.out.println("dd");
        String summary = jobCareerAiService.getResumeSummary(resumeId);
        map.put("result", summary);
        return map;
    }

    @RequestMapping("getResumeScore")
    public Map<String, Object> getResumeScore(@RequestParam("resumeId") int resumeId) {
        Map<String, Object> map = new HashMap<>();
        // System.out.println("lekjalrkw");
        String score = jobCareerAiService.getResumeScore(resumeId);
        map.put("result", score);
        return map;
    }


}

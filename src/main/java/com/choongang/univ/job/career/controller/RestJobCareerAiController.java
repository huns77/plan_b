package com.choongang.univ.job.career.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.service.JobCareerAiServiceImpl;


@RestController
@RequestMapping("api/job/ai")
public class RestJobCareerAiController {
    @Autowired
    private JobCareerAiServiceImpl jobCareerAiService;

    // @RequestMapping("aireq")
    // public Map<String, Object> test(@RequestParam("param") String param) {
    //     Map<String, Object> map = new HashMap<>();
    //     map.put("result", jobCareerAiService.getApiKey());
    //     return map;
    // }
    public Map<String, Object> getResumeSummary() {
        Map<String, Object> map = new HashMap<>();
        // String resumeScore = "";
        jobCareerAiService.getResumeSummary();
        map.put("result", "success");
        return map;
    }


}

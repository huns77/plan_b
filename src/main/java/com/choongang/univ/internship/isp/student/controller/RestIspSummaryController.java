package com.choongang.univ.internship.isp.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.internship.isp.student.service.OpenAiService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/internship/isp/student")
public class RestIspSummaryController {
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;

    private final OpenAiService openAiService;

    @GetMapping("summarize/{recruitId}")
    public ResponseEntity<String> summarizeByRecruitId(@PathVariable("recruitId") int recruitId) {
        String summary = ispApplicationService.summarizeByRecruitId(recruitId);
        return ResponseEntity.ok(summary);
    }

}

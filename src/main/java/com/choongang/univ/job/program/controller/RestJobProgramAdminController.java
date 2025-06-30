package com.choongang.univ.job.program.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.program.service.JobProgramAdminServiceImpl;

@RestController
@RequestMapping("/api/job/program/admin")
public class RestJobProgramAdminController {

    @Autowired
    private JobProgramAdminServiceImpl jobProgramAdminService;

    @PostMapping("/toggleReview")
    public ResponseEntity<Map<String, Object>> toggleReview(@RequestBody Map<String, Object> request) {
        Integer reviewId = (Integer) request.get("reviewId");
        String isVisible  = (String) request.get("isVisible");

        boolean success = jobProgramAdminService.toggleReviewHidden(reviewId, isVisible);

        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("isVisible", isVisible);
        return ResponseEntity.ok(response);
    }
}

package com.choongang.univ.job.program.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.program.service.JobProgramStudentServiceImpl;

@RestController
@RequestMapping("/api/job/program/student")
public class RestJobProgramStudentController {

    @Autowired
    private JobProgramStudentServiceImpl jobProgramStudentService;

    // 후기 더보기 버튼 누르면 뜨는 후기 전체 목록 모달
    @RequestMapping("/getReviewListByProgramId")
    public List<Map<String, Object>> getReviewListByProgramId(@RequestParam("programId") int programId) {
        return jobProgramStudentService.getVisibleReviewList(programId);
    }


}

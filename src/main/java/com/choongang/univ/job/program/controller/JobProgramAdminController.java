package com.choongang.univ.job.program.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramServiceImpl;

@Controller
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    @Autowired
    private JobProgramServiceImpl jobProgramService;

    // [관리자]프로그램 등록
    @RequestMapping("registerProgramProcess")
    public String registerProgramProcess(@ModelAttribute JobProgramDto jobProgramDto) {

        jobProgramService.registerProgram(jobProgramDto);

        return "job/program/admin/programListPage";
    }

}

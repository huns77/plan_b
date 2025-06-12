package com.choongang.univ.job.program.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramServiceImpl;

@Controller
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    @Autowired
    private JobProgramServiceImpl jobProgramService;

    // [관리자]프로그램 등록 페이지
    @RequestMapping("registerProgramPage")
    public String registerProgramPage() {
        return "job/program/admin/registerProgramPage";
    }

    // [관리자]프로그램 등록
    @RequestMapping("registerProgramProcess")
    public String registerProgramProcess(@ModelAttribute JobProgramDto jobProgramDto) {

        // + 파일 업로드 아직 안함

        // 1. 프로그램 등록
        jobProgramService.registerProgram(jobProgramDto);

        // 2. 프로그램 등록 - 상세이미지 리스트 연결 후 등록
        List<JobProgramDetailImageDto> detailImages = jobProgramDto.getDetailImageList();
        if(detailImages != null) {
            for(JobProgramDetailImageDto detailImageDto : detailImages) {
                detailImageDto.setProgramId(jobProgramDto.getProgramId()); // 외래키 연결
                jobProgramService.registerProgramDetailImage(detailImageDto);
            }
        }

        return "job/program/admin/programListPage";
    }

}

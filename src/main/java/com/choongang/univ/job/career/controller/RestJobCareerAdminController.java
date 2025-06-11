package com.choongang.univ.job.career.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerIndustryMiddleSectorDto;
import com.choongang.univ.job.career.service.JobCareerAdminServiceImpl;

@RestController
@RequestMapping("api/job/admin")
public class RestJobCareerAdminController {
    @Autowired
    private JobCareerAdminServiceImpl jobCareerAdminService;

    @RequestMapping("getIndustryMiddleSectorList")
    public List<JobCareerIndustryMiddleSectorDto> getIndustryMiddleSectorList(@RequestParam("industrySectorId") int industrySectorId) {
        List<JobCareerIndustryMiddleSectorDto> industryMiddleSectorList = jobCareerAdminService.getIndustryMiddleSectorList(industrySectorId);
        System.out.println(industryMiddleSectorList);
        return industryMiddleSectorList;
    }

}

package com.choongang.univ.job.career.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;

@RestController
@RequestMapping("api/job/career/company")
public class RestJobCareerCompanyController {
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    @RequestMapping("getMiddleWorkCategoryList")
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(@RequestParam("workCategoryId") int workCategoryId) {
        List<JobCareerMiddleWorkCategoryDto> middleWorkCategoryList = jobCareerCompanyService.findJobCareerMiddleWorkCategoryByMajorCategoryId(workCategoryId);
        System.out.println(middleWorkCategoryList);
        return middleWorkCategoryList;
    }
}

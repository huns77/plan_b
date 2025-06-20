package com.choongang.univ.job.career.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @RequestMapping("changeApplyResult")
    public Map<String, Object> changeApplyResult (
        @RequestParam("applicationId") int applicationId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyResultById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("changeApplicationIsRead")
    public Map<String, Object> changeApplicationIsRead (
        @RequestParam("applicationId") int applicationId
    ) {
        System.out.println("컨트 changeApplicationIsRead applicationId " + applicationId);
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyIsReadById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("changeApplyResultNotPass")
    public Map<String, Object> changeApplyResultNotPass (
        @RequestParam("applicationId") int applicationId
    ) {
        // System.out.println("컨트 changeApplicationIsRead applicationId " + applicationId);
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyResulttNotPassById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("findCompanyAddress")
    public Map<String, Object> findCompanyAddress (
        @RequestParam("companyId") int companyId
    ) {
        Map<String, Object> map = new HashMap<>();
        String companyOriginalAddress = jobCareerCompanyService.findCompanyAddress(companyId);
        System.out.println("companyOriginalAddress 컨트 : " + companyOriginalAddress);

        map.put("result", companyOriginalAddress);
        return map;
    }



}

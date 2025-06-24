package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMiddleCategoryDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/career/company")
public class RestJobCareerCompanyController {
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    @RequestMapping("getMiddleWorkCategoryList")
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(@RequestParam("workCategoryId") int workCategoryId) {
        List<JobCareerMiddleWorkCategoryDto> middleWorkCategoryList = jobCareerCompanyService.findJobCareerMiddleWorkCategoryByMajorCategoryId(workCategoryId);
        // System.out.println(middleWorkCategoryList);
        return middleWorkCategoryList;
    }

    @RequestMapping("getMiddleRegionCategoryList")
    public List<JobCareerRegionMiddleCategoryDto> findJobCareerMiddleRegionCategoryByMajorCategoryId(@RequestParam("regionCategoryId") int regionCategoryId
    ) {
        List<JobCareerRegionMiddleCategoryDto> middleRegionCategoryList = jobCareerCompanyService.findRegionMiddleCategoryByMajorCategoryId(regionCategoryId);
        // System.out.println(middleRegionCategoryList);
        return middleRegionCategoryList;
    }

    @RequestMapping("findAllRecruitmentByCompanyId")
    public List<Map<String,Object>> findAllRecruitmentByCompanyId(
        HttpSession session,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        // System.out.println("레스트쪽 " + exRelationDto);
        // System.out.println("레스트쪽 " + searchOption);
        // System.out.println("레스트쪽 " + searchWord);

        if (exRelationDto == null) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", true);
            errorMap.put("message", "로그인이 필요합니다.");
            return List.of(errorMap);
        }

        JobCareerExternalCompanyDto companyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationDto.getId());
        List<Map<String,Object>> recruitmentList = jobCareerCompanyService.findAllExternalRecruitmentPostingByCompanyId(companyDto.getId(), searchOption, searchWord);
        // System.out.println(middleWorkCategoryList);
        // 오늘 날짜 가져오기
        LocalDate today = LocalDate.now();

        for(Map<String,Object> post : recruitmentList) {
            // 해당 공고에 대한 지원인원 수 찾기
            int apply_count = jobCareerCompanyService.findApplicationCountByRecruitmentId(Integer.parseInt(post.get("recruitment_id").toString()));
            post.put("apply_count", apply_count);
            // created_at 값을 문자열로 가져오기
            String createdAtStr = post.get("created_at").toString();
            String recruitmentTitle = post.get("recruitment_title").toString();
            String summaryRecruitmentTitle;
            if (recruitmentTitle.length() >= 10) {
                summaryRecruitmentTitle = recruitmentTitle.substring(0, 10);
                summaryRecruitmentTitle += "...";
            } else {
                summaryRecruitmentTitle = recruitmentTitle;
            }

            if (createdAtStr.length() > 16) {
                createdAtStr = createdAtStr.substring(0, 16);  // "yyyy-MM-dd HH:mm"
            }

            // 잘라낸 값을 Map에 넣기
            post.put("created_at", createdAtStr);

            // 공고 마감일과 마감 상태를 가져오기
            LocalDate applyDeadline = LocalDate.parse(post.get("apply_deadline").toString());
            String isEnd = post.get("is_end").toString();

            // 마감 여부 결정
            String isExpired = "채용중";
            if(applyDeadline.isBefore(today) || "Y".equals(isEnd)) {
                isExpired = "마감";
            }
            post.put("isExpired", isExpired);
            post.put("summaryRecruitmentTitle", summaryRecruitmentTitle);

        }

        return recruitmentList;
    }

    @RequestMapping("findRecruitmentDetailById")
    public Map<String,Object> findRecruitmentDetailById (
        HttpSession session,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", true);
            errorMap.put("message", "로그인이 필요합니다.");
            return errorMap;
        }

        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        System.out.println(recruitmentDetailData);
        return recruitmentDetailData;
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

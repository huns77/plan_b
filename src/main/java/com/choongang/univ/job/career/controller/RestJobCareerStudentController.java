package com.choongang.univ.job.career.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

@RestController
@RequestMapping("api/job/student")
public class RestJobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    // 학생의 모든 이력서 가져오기(이미 지원해서 읽혀졌는지 여부 생각 안하고!!!)
    @RequestMapping("findResumeByStudentId")
    public Map<String, Object> findResumeByStudentId (
        @ModelAttribute("studentLoginInfo") StudentDto studentLoginInfo, @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = new HashMap<>();
        if(studentLoginInfo != null) {
            // 공고 정보 일부 가져오기
            Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
            map.put("recruitmentDetailData", recruitmentDetailData);
            // 이력서 리스트 가져오기
            List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeListByStudentId(studentLoginInfo.getId());
            map.put("result", jobCareerResumeDtoList);
        } else {
            map.put("result", "fail");
        }
        return map;
    }

    @RequestMapping("findResumeTitleByIdAndRecruitmentTitleById")
    public Map<String, Object> findResumeTitleByIdAndRecruitmentTitleById (
        @RequestParam("resumeId") int resumeId,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = jobCareerStudentService.findResumeTitleAndRecruitmentTitle(resumeId, recruitmentId);
        // System.out.println(map);
        return map;
    }

    @RequestMapping("registerApplication")
    public Map<String, Object> registerApplication (
        @RequestParam("resumeId") int resumeId,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.registerApplication(resumeId, recruitmentId);
        map.put("result", "success");
        // System.out.println(map);
        return map;
    }


    @RequestMapping("recruitmentDetailPage")
    public Map<String, Object> recruitmentDetailPage(
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String,Object> map = jobCareerStudentService.findRecruitmentDetailInfoById(recruitmentId);
        // System.out.println(map);
        return map;
    }

    @RequestMapping("plusReadCount")
    public Map<String, Object> plusReadCount(
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.plusReadCount(recruitmentId);
        map.put("result", "success");
        return map;
    }


}

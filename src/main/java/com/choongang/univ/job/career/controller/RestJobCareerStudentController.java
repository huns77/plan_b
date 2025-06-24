package com.choongang.univ.job.career.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/student")
public class RestJobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    // 학생 정보 받아오기
    @RequestMapping("findStudentInfo")
    public Map<String, Object> findStudentInfo (
        HttpSession session
    ) {
        Map<String, Object> map = new HashMap<>();
        // 세션에서 로그인된 사용자 정보 가져오기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            map.put("result", studentDto);
        } else {
            map.put("result", "fail");
        }
        return map;
    }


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
            map.put("resumeCount", jobCareerResumeDtoList.size());
        } else {
            map.put("result", "fail");
            map.put("resumeCount", "fail");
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

    @RequestMapping("cancleApply")
    public Map<String, Object> cancleApply(
        @RequestParam("applicationId") int applicationId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.cancleApply(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("findApplyPassDataByStudentId")
    public List<Map<String,Object>> findApplyPassDataByStudentId(
        @RequestParam("studentId") int studentId
    ) {
        List<Map<String,Object>> dataList = jobCareerStudentService.findApplyPassDataByStudentId(studentId);
        return dataList;
    }


    @RequestMapping("processApplyPassIdList")
    public Map<String,Object> processApplyPassIdList(
        @RequestBody List<Integer> applyIdList
    ) {
        Map<String, Object> map = new HashMap<>();
        // 전달받은 지원 ID 확인
        for (Integer applicationId : applyIdList) {
            // System.out.println("받은 지원 ID: " + applicationId);
            // 여기에 실제 처리 로직 넣기 (예: 읽음 처리 등)
            jobCareerStudentService.updateApplication(applicationId);
        }
        map.put("result", "success");
        return map;
    }


}

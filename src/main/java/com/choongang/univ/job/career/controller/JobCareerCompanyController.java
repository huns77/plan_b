package com.choongang.univ.job.career.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/company")
public class JobCareerCompanyController {
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;


    @RequestMapping("companyLoginPage")
    public String companyLoginPage() {
        return "job/career/company/companyLoginPage";
    }

    @RequestMapping("companyLoginProcess")
    public String companyLoginProcess(
        HttpSession session,
        @RequestParam("accountName") String accountName,
        @RequestParam("password") String password
    ) {
        ExRelationDto exRelationLoginInfo = jobCareerCompanyService.findCompanyByAccountNameAndPassword(accountName, password);
        if(exRelationLoginInfo != null) {
            session.setAttribute("exRelationLoginInfo", exRelationLoginInfo); // 해당 사람에 대한 정보(값) 저장. 이게 아주 중요한 코드임
            // System.out.println(session.getAttribute("exRelationLoginInfo"));
            return "redirect:/job/career/company/companyMainPage";
        } else {
            System.out.println("로그인안됨");
            return "/job/career/company/companyLoginFail";
        }
    }

    @RequestMapping("logoutProcess")
    public String logoutProcess(HttpSession session) {
        session.invalidate();
        return "redirect:/job/career/company/companyLoginPage";
    }

    @RequestMapping("companyMainPage")
    public String companyMainPage() {
        return "job/career/company/companyMainPage";
    }

    @RequestMapping("companyRegisterRecruitment")
    public String companyRegisterRecruitment(Model model) {
        // 모집 직무 대분류
        List<JobCareerMajorWorkCategoryDto> jobCareerMajorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        // 근무 형태 분류
        List<JobCareerEmploymentTypeDto> jobCareerEmploymentTypeList = jobCareerCompanyService.findAllEmploymentType();

        model.addAttribute("jobCareerMajorWorkCategoryList", jobCareerMajorWorkCategoryList);
        model.addAttribute("jobCareerEmploymentTypeList", jobCareerEmploymentTypeList);

        return "job/career/company/companyRegisterRecruitment";
    }

    @RequestMapping("registerRecruitmentProcess")
    public String registerRecruitmentProcess(
        // 채용 공고 등록
        @ModelAttribute JobCareerRecruitmentPostingDto params,
        @RequestParam("middleWorkCategoryId") int middleWorkCategoryId,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo
    ) {
        System.out.println(params);
        System.out.println(middleWorkCategoryId);
        System.out.println(exRelationLoginInfo);
        // 채용 공고에 기업 아이디 넣기
        params.setExternalCompanyId(exRelationLoginInfo.getId());
        // 일단 채용 공고 먼저 등록하기
        int recruitmentId = jobCareerCompanyService.registerRecruitment(params);
        // 채용공고 번호 가져와서 직무 번호 넣기
        jobCareerCompanyService.registerRecruitmentWorkCategory(recruitmentId, middleWorkCategoryId);

        // 이거 채용 공고 목록으로 리다이렉트
        return "redirect:/job/career/company/recruitmentListPage";
    }

}

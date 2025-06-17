package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.controller.AdminController;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/company")
public class JobCareerCompanyController {

    private final AdminController adminController;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;


    JobCareerCompanyController(AdminController adminController) {
        this.adminController = adminController;
    }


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
        // System.out.println(params);
        // System.out.println(middleWorkCategoryId);
        // System.out.println(exRelationLoginInfo);
        // exRelationLoginInfo에 해당하는 외부 기업 값 가져오기
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        // 채용 공고에 기업 아이디 넣기
        params.setExternalCompanyId(jobCareerExternalCompanyDto.getId());
        // 일단 채용 공고 먼저 등록하기
        JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto = new JobCareerRecruitmentWorkCategoryDto();
        JobCareerRecruitmentWorkCategoryDto.setMiddleWorkCategoryId(middleWorkCategoryId);
        jobCareerCompanyService.registerRecruitment(JobCareerRecruitmentWorkCategoryDto, params);
        // 이거 채용 공고 목록으로 리다이렉트
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("recruitmentListPage")
    public String recruitmentListPage(
        // 채용 공고 목록
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo,
        Model model
    ) {
        // 먼저 로그인한 외부 관계자의 외부 기업 정보 가져오기
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        //
        List<Map<String,Object>> recruitmentPostingList = jobCareerCompanyService.findAllExternalRecruitmentPostingByCompanyId(jobCareerExternalCompanyDto.getId());
        // 오늘 날짜 가져오기
        LocalDate today = LocalDate.now();


        for(Map<String,Object> post : recruitmentPostingList) {
            // created_at 값을 문자열로 가져오기
            String createdAtStr = post.get("created_at").toString();
            String recruitmentTitle = post.get("recruitment_title").toString();
            String summaryRecruitmentTitle;
            if (recruitmentTitle.length() >= 15) {
                summaryRecruitmentTitle = recruitmentTitle.substring(0, 15);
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
        model.addAttribute("recruitmentPostingList", recruitmentPostingList);
        // System.out.println(recruitmentPostingList);
        return "job/career/company/recruitmentListPage";
    }

    // 채용 공고 상세 조회
    @RequestMapping("recruitmentDetailPage")
    public String recruitmentDetailPage(Model model, @RequestParam("recruitmentId") int recruitmentId) {
        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        model.addAttribute("recruitmentDetailData", recruitmentDetailData);

        // 이거 채용 공고 상세 내용 페이지로
        return "job/career/company/recruitmentDetailPage";
    }

    // 공고 수정 페이지
    @RequestMapping("recruitmentUpdatePage")
    public String recruitmentUpdatePage(Model model, @RequestParam("recruitmentId") int recruitmentId) {
        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        model.addAttribute("recruitmentDetailData", recruitmentDetailData);
        // recruitmentDetailData 여기 들은 중분류에 해당하는 대분류의 중분류 값을 불러와야함;;;;
        // 그리고 얘가 선택한 중분류 값도 불러와야 하네....

        // 공고에서 선택한 직무 중분류값 가져오기
        JobCareerRecruitmentWorkCategoryDto jobCareerRecruitmentWorkCategoryDto = jobCareerCompanyService.findRecruitmentWorkCategory(recruitmentId);
        model.addAttribute("jobCareerRecruitmentWorkCategoryDto", jobCareerRecruitmentWorkCategoryDto);
        // 직무중분류부터 뭔지 가져오기
        JobCareerMiddleWorkCategoryDto selectedMiddleCategory = jobCareerCompanyService.findWorkMiddleCategoryById(jobCareerRecruitmentWorkCategoryDto.getMiddleWorkCategoryId());
        model.addAttribute("selectedMiddleCategory", selectedMiddleCategory);
        // 직무 중분류로 가서 해당하는 대분류값 가져오기..
        JobCareerMajorWorkCategoryDto selectedMajorCategoryDto = jobCareerCompanyService.findWorkMajorCategoryById(selectedMiddleCategory.getMajorCategoryId());
        model.addAttribute("selectedMajorCategoryDto", selectedMajorCategoryDto);
        // 모집 직무 대분류
        List<JobCareerMajorWorkCategoryDto> jobCareerMajorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        model.addAttribute("jobCareerMajorWorkCategoryList", jobCareerMajorWorkCategoryList);
        // 근무 형태 분류
        List<JobCareerEmploymentTypeDto> jobCareerEmploymentTypeList = jobCareerCompanyService.findAllEmploymentType();
        model.addAttribute("jobCareerEmploymentTypeList", jobCareerEmploymentTypeList);
        // 산업 대분류랑 근무형태랑 등록 폼에 있던 거 다 가져와야 함...
        List<JobCareerMiddleWorkCategoryDto> allMiddleCategoryList = jobCareerCompanyService.findWorkMiddleCategoryByMajorCategoryId(selectedMajorCategoryDto.getId());
        model.addAttribute("allMiddleCategoryList", allMiddleCategoryList);
        // System.out.println(model);
        return "job/career/company/recruitmentUpdatePage";
    }

    @RequestMapping("updateRecruitmentProcess")
    public String updateRecruitmentProcess(
        @RequestParam("recruitmentId") int recruitmentId,
        @RequestParam("middleWorkCategoryId") int middleWorkCategoryId,
        @ModelAttribute JobCareerRecruitmentPostingDto params
    ) {
        // System.out.println(recruitmentId);
        // System.out.println(middleWorkCategoryId);
        params.setId(recruitmentId);
        // System.out.println(params);
        jobCareerCompanyService.updateRecruitment(params);
        jobCareerCompanyService.deleteRecruitmentWorkCategoryById(params.getId());
        JobCareerRecruitmentWorkCategoryDto workCategoryDto = new JobCareerRecruitmentWorkCategoryDto();
        workCategoryDto.setRecruitmentId(params.getId());
        workCategoryDto.setMiddleWorkCategoryId(middleWorkCategoryId);
        jobCareerCompanyService.registerRecruitmentWorkCategory(workCategoryDto);

        return "redirect:/job/career/company/recruitmentDetailPage?recruitmentId=" + recruitmentId;
    }

    @RequestMapping("deleteRecruitmentProcess")
    public String deleteRecruitmentProcess(@RequestParam("recruitmentId") int recruitmentId) {
        jobCareerCompanyService.deleteRecruitmentWorkCategoryById(recruitmentId);
        jobCareerCompanyService.deleteRecruitmentById(recruitmentId);
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("endRecruitmentProcess")
    public String endRecruitmentProcess(@RequestParam("recruitmentId") int recruitmentId) {
        jobCareerCompanyService.updateRecruitmentIsEndById(recruitmentId);
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("companyApplicationListPage")
    public String companyApplicationListPage(
        // @ModelAttribute JobCareerRecruitmentPostingDto params,
        // @RequestParam("middleWorkCategoryId") int middleWorkCategoryId,
        // @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo
    ) {

        // 테이블 = 지원 번호, 지원자 성명, 공고 제목, 생년월일, 접수일자, 희망연봉, 지원직무, 열람여부, 지원상태

        // 끌어올거 지원내역, 채용공고, 이력서, 채용공고 직무 중분류, 직무 중분류, 직무 대분류



        return "job/career/company/companyApplicationListPage";
    }




}

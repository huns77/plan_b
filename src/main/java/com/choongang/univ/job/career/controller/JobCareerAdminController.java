package com.choongang.univ.job.career.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.career.dto.JobCareerCompanyTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerIndustrySectorDto;
import com.choongang.univ.job.career.service.JobCareerAdminServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

@Controller
@RequestMapping("job/admin")
public class JobCareerAdminController {
    @Autowired
    private JobCareerAdminServiceImpl jobCareerAdminService;


    @RequestMapping("externalcompany/registerCompanyPage")
    public String registerCompanyPage(Model model
    ) {
        List<JobCareerIndustrySectorDto> industrySectorDtoList = jobCareerAdminService.getAllIndustrySectorDto();
        List<JobCareerCompanyTypeDto> CompanyTypeList = jobCareerAdminService.findAllJobCareerCompanyTypeDto();
        model.addAttribute("industrySectorDtoList", industrySectorDtoList);
        model.addAttribute("CompanyTypeList", CompanyTypeList);
        return "job/admin/externalcompany/registerCompanyPage";
    }

    @RequestMapping("externalcompany/registerCompanyProcess")
    public String registerCompany (
        // 외부 기업 등록
        @ModelAttribute JobCareerExternalCompanyDto params,
        // @RequestParam("accountName") String accountName,
        // @RequestParam("password") String password,
        @ModelAttribute ExRelationDto exRelationDto,
        @ModelAttribute("adminLoginInfo") AdministrationDto admin,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress
    ) {
        // params.setAdministratorId(admin.getId());
        // System.out.println(params);
        // jobCareerAdminService.registerCompany(params, exRelationDto);
        return "redirect:/job/admin/externalcompany/externalCompanyList";
    }

    @RequestMapping("externalcompany/externalCompanyList")
    public String externalCompanyList(Model model) {
        List<JobCareerIndustrySectorDto> industrySectorDtoList = jobCareerAdminService.getAllIndustrySectorDto();
        List<JobCareerCompanyTypeDto> CompanyTypeList = jobCareerAdminService.findAllJobCareerCompanyTypeDto();
        model.addAttribute("industrySectorDtoList", industrySectorDtoList);
        model.addAttribute("CompanyTypeList", CompanyTypeList);
        return "job/admin/externalcompany/externalCompanyList";
    }

}

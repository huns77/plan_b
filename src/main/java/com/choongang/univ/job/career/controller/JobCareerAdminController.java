package com.choongang.univ.job.career.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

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
    public String registerCompanyPage(
        Model model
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
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "uploadFiles", required = false) MultipartFile uploadFiles
    ) {
        // params.setAdministratorId(admin.getId());
        System.out.println("어드민 컨트롤러 fullAddress " + params);
        System.out.println("어드민 컨트롤러 fullAddress " + uploadFiles);

        try{
            if(uploadFiles != null) {
                // String filename = multipartFile.getOriginalFilename();
                // // multipartFile.getBytes();
                // multipartFile.transferTo(new File("C:/uploadFiles/" + filename));

                // 데이터가 채워진 경우
                Map<String, Object> companyLogo = jobCareerAdminService.saveImage(uploadFiles.getBytes(), uploadFiles.getOriginalFilename());
                params.setLink((String)companyLogo.get("location"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        String fullAddress = jobCareerAdminService.mergeAddress(basicAddress, detailAddress);
        System.out.println("어드민 컨트롤러 fullAddress " + fullAddress);
        params.setAddress(fullAddress);

        // System.out.println(params);
        jobCareerAdminService.registerCompany(params, exRelationDto);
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

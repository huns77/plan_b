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
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/admin")
public class JobCareerAdminController {
    @Autowired
    private JobCareerAdminServiceImpl jobCareerAdminService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;


    @RequestMapping("externalcompany/registerCompanyPage")
    public String registerCompanyPage(
        Model model,
        HttpSession session
    ) {

        AdministrationDto adminLoginInfo = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminLoginInfo == null) {
            return "redirect:/portal/adminLoginPage?redirectUrl=/job/admin/externalcompany/registerCompanyPage"; // 로그인 페이지로 리디렉션
        }

        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "registerCompanyPage");


        List<JobCareerIndustrySectorDto> industrySectorDtoList = jobCareerAdminService.getAllIndustrySectorDto();
        List<JobCareerCompanyTypeDto> CompanyTypeList = jobCareerAdminService.findAllJobCareerCompanyTypeDto();
        model.addAttribute("industrySectorDtoList", industrySectorDtoList);
        model.addAttribute("CompanyTypeList", CompanyTypeList);

        Integer latestCompanyId = jobCareerAdminService.findLatestId();
        String thisYear = jobCareerAdminService.getThisYearToString();
        int nextNumber;
        String newAccountName = "E" + thisYear + "01"; // 취창 기본 01
        if (latestCompanyId == null) {
            // System.out.println("가장 최신 Company ID가 없습니다. '001' 값 삽입 로직을 실행합니다.");
            newAccountName += "001";
        } else {
            nextNumber = latestCompanyId + 1;
            String numStr;
            if (nextNumber < 10) {
                numStr = "00" + nextNumber;
            } else if (nextNumber < 100) {
                numStr = "0" + nextNumber;
            } else {
                numStr = String.valueOf(nextNumber);
            }
            newAccountName += numStr;
        }
        model.addAttribute("newAccountName", newAccountName);

        // System.out.println("newAccountName " + newAccountName);
        // System.out.println("latestCompanyId " + latestCompanyId);

        return "job/admin/externalcompany/registerCompanyPage";
    }

    @RequestMapping("externalcompany/registerCompanyProcess")
    public String registerCompany (
        // 외부 기업 등록
        @ModelAttribute JobCareerExternalCompanyDto params,
        // @RequestParam("accountName") String accountName,
        // @RequestParam("password") String password,
        @ModelAttribute ExRelationDto exRelationDto,
        HttpSession session,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "uploadFiles", required = false) MultipartFile uploadFiles
    ) {
        AdministrationDto adminLoginInfo = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminLoginInfo == null) {
            return "redirect:/portal/adminLoginPage?redirectUrl=/job/admin/externalcompany/registerCompanyPage"; // 로그인 페이지로 리디렉션
        }
        params.setAdministratorId(adminLoginInfo.getId());
        // params.setAdministratorId(admin.getId());
        // System.out.println("어드민 컨트롤러 fullAddress " + params);
        // System.out.println("어드민 컨트롤러 fullAddress " + uploadFiles);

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
        // System.out.println("어드민 컨트롤러 fullAddress " + fullAddress);
        params.setAddress(fullAddress);

        // System.out.println(params);
        jobCareerAdminService.registerCompany(params, exRelationDto);
        return "redirect:/job/admin/externalcompany/externalCompanyList";
    }



    @RequestMapping("externalcompany/externalCompanyList")
    public String externalCompanyList(
        HttpSession session,
        Model model,
        @RequestParam(value = "CompanyName", required = false) String CompanyName
    ) {
        AdministrationDto adminLoginInfo = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminLoginInfo == null) {
            return "redirect:/portal/adminLoginPage"; // 로그인 페이지로 리디렉션
        }
        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "externalCompanyList");

        List<Map<String,Object>> companyList = jobCareerCompanyService.findAllCompany(CompanyName);
        System.out.println(companyList);
        model.addAttribute("companyList", companyList);


        return "job/admin/externalcompany/externalCompanyList";
    }

}

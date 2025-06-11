package com.choongang.univ.job.career.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
}

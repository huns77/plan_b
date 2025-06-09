package com.choongang.univ.portal.auth.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("portal")
public class MemberAuthController {

    @RequestMapping("exRelationLoginPage")
    public String exRelationLogin() {
        int a = 10;
        System.out.println(a);
        a++;
        System.out.println("a = " + a);
        a--;
        System.out.println("a = " + a);
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum += i;
        }
        System.out.println("sum = " + sum);

        for(int i=0; i<10; i++) {
            for(int j=0; j<10; j++) {
                System.out.println("i = " + i + ", j = " + j);
            }
        }


        return "/portal/auth/login/exRelationLoginPage";
    }

    @RequestMapping("adminRegisterPage")
    public String adminRegisterPage() {
        return "/portal/auth/register/adminRegisterPage";
    }

    @RequestMapping("adminLoginPage")
    public String adminLoginPage() {
        return "/portal/auth/login/adminLoginPage";
    }

    @RequestMapping("professorRegisterPage")
    public String professorRegisterPage() {
        return "/portal/auth/register/professorRegisterPage";
    }

    @RequestMapping("profLoginPage")
    public String profLoginPage() {
        return "/portal/auth/login/profLoginPage";
    }

    @RequestMapping("studentRegisterPage")
    public String studentRegisterPage() {
        return "/portal/auth/register/studentRegisterPage";
    }

    @RequestMapping("studentLoginPage")
    public String studentLoginPage() {
        return "/portal/auth/login/studentLoginPage";
    }



}

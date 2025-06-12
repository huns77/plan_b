package com.choongang.univ.job.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/job")
public class JobCommonController {
    // 하소희 : 관리자 로그아웃이 RestController에만 보여서 답답해서 만듦
    @RequestMapping("logoutProcess")
    public String logoutProcess(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/job";
    }

}

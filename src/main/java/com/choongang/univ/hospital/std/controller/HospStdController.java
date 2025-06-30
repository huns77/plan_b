package com.choongang.univ.hospital.std.controller;

import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Controller
@RequestMapping("hospital")
@RequiredArgsConstructor
public class HospStdController {

    @RequestMapping("history")
    public String history() {
        return "hospital/student/studentHistory";
    }

    @GetMapping("openai")
    public String openai(HttpSession session, Model model,
                         @RequestParam(value = "redirectUrl", required = false) String redirectUrl) {
        StudentDto user = (StudentDto) session.getAttribute("studentLoginInfo");
        if (user == null) {
            // 로그인 페이지로 리다이렉트, 원래 요청 URL을 파라미터로 넘겨줍니다
            String target = (redirectUrl != null ? redirectUrl : "/hospital/openai");
            return "redirect:/portal/studentLoginPage?redirectUrl=" + target;
        }
        // 로그인 된 상태면 학생 이름을 뷰에 전달
        model.addAttribute("studentName", user.getName());
        return "hospital/student/studentOpenAi";
    }
}

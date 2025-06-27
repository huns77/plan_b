package com.choongang.univ.barrierfree.donation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.choongang.univ.barrierfree.donation.service.DonationService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @RequestMapping("donationMain")
    public String donationMain() {
        return "barrierfree/donation/donationMain";
    }

    // ✅ 결제 성공 처리
    @GetMapping("/donation/success")
    public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session, Model model) {
        String tid = (String) session.getAttribute("tid");

        if (tid == null) {
            model.addAttribute("error", "결제 준비가 선행되지 않았습니다.");
            return "barrierfree/donation/donationMain"; // forward
        }

        try {
            var result = donationService.kakaoPayApprove(tid, pgToken);
            model.addAttribute("result", result);
            return "barrierfree/donation/donationSucess"; // 성공 페이지
        } catch (Exception e) {
            model.addAttribute("error", "결제 승인 중 오류 발생: " + e.getMessage());
            return "barrierfree/donation/donationMain"; // forward
        }
    }
}

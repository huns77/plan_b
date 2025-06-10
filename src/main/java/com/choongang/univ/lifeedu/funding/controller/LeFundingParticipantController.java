package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.choongang.univ.lifeedu.funding.service.LeFundingParticipantService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class LeFundingParticipantController {

    @Autowired
    private LeFundingParticipantService leFundingParticipantService;

    @RequestMapping("/detail/{fundingId}/participants")
    public String showParticipantTab(@PathVariable("fundingId") int fundingId, Model model) {
    List<Map<String, Object>> participantList = leFundingParticipantService.getParticipantsByFundingId(fundingId);
    model.addAttribute("participantList", participantList);  // ← 모델에 등록
    return "lifeedu/funding/tab/tab-participants";           // ← html 파일로 이동
    }
}

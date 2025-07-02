package com.choongang.univ.lifeedu.funding.controller;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingImageDto;

import com.choongang.univ.lifeedu.funding.service.LeFundingAdminService;
import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/lifeedu/admin/funding")
public class LeFundingAdminController {

    @Autowired
    private LeFundingAdminService leFundingAdminService;
    @Autowired
    private LeFundingService leFundingService;


    // 펀딩 상세보기
    @GetMapping("/{id}")
    public String fundingDetail(@PathVariable("id") int id, Model model) {
        // 펀딩 정보 가져오기
        LeFundingDto funding = leFundingAdminService.getFundingDetail(id);

        // 신청자 정보 가져오기
        LeStudentDto student = leFundingAdminService.getStudentById(funding.getStudentId());

        // 상태와 분류 한글 라벨 추가
        String categoryLabel;
        switch (funding.getCategory()) {
            case "CURRICULUM":
                categoryLabel = "교육";
                break;
            case "WELFARE":
                categoryLabel = "복지/편의시설";
                break;
            case "SUPPORT":
                categoryLabel = "장비/물품지원";
                break;
            case "ETC":
                categoryLabel = "기타";
                break;
            default:
                categoryLabel = "기타";
                break;
        }

        String statusLabel;
        switch (funding.getStatus()) {
            case "SUBMITTED":
                statusLabel = "제출됨";
                break;
            case "APPROVED":
                statusLabel = "승인됨";
                break;
            case "REJECTED":
                statusLabel = "반려됨";
                break;
            case "OPENED":
                statusLabel = "오픈됨";
                break;
            case "CLOSED":
                statusLabel = "마감됨";
                break;
            case "CLOSED_SUCCESS":
                statusLabel = "펀딩 성공";
                break;
            case "CLOSED_FAIL":
                statusLabel = "펀딩 실패";
                break;
            default:
                statusLabel = "알 수 없음";
                break;
        }

        model.addAttribute("funding", funding);
        model.addAttribute("studentName", student != null ? student.getName() : "이름 없음");
        model.addAttribute("categoryLabel", categoryLabel);
        model.addAttribute("statusLabel", statusLabel);

        // 이미지 리스트 불러오기 (기존 서비스에 이 메서드가 있다면)
        List<LeFundingImageDto> images = leFundingService.getFundingImagesByFundingId(id);
        model.addAttribute("imagesList", images);

        return "lifeedu/funding/admin/fundingAdminDetail";
    }

    // 펀딩 상태 수정
    @PostMapping("/updateStatus")
    public String updateFundingStatus(@RequestParam("id") int id,
            @RequestParam("status") String status) {
        leFundingAdminService.updateFundingStatus(id, status);
        return "redirect:/lifeedu/admin/funding";
    }

    // 펀딩 삭제
    @PostMapping("/delete")
    public String deleteFunding(@RequestParam("id") int id) {
        leFundingAdminService.deleteFunding(id);
        return "redirect:/lifeedu/admin/funding";
    }

    // 펀딩 관리자 메인 및 상태별 조회
    @GetMapping
    public String fundingList(@RequestParam(name = "status", required = false) String status,
                              @RequestParam(name = "keyword", required = false) String keyword,
                              Model model,
                              HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            return "redirect:/portal/adminLoginPage?redirectUrl=/lifeedu/admin/funding";
        }

        List<Map<String, Object>> fundingList = leFundingAdminService.getFundingList(status, keyword);
        List<Map<String, Object>> statusCountList = leFundingAdminService.countFundingByStatus();

        model.addAttribute("fundingList", fundingList);
        model.addAttribute("statusCountList", statusCountList);

        return "lifeedu/funding/admin/fundingAdmin";
    }
    
}

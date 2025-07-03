package com.choongang.univ.lifeedu.funding.controller;

import com.choongang.univ.lifeedu.funding.dto.LeFundingRejectionReasonDto;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingImageDto;

import com.choongang.univ.lifeedu.funding.service.LeFundingAdminService;
import com.choongang.univ.lifeedu.funding.service.LeFundingRejectionReasonService;
import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/lifeedu/admin/funding")
public class LeFundingAdminController {

    @Autowired
    private LeFundingAdminService leFundingAdminService;
    @Autowired
    private LeFundingService leFundingService;
    @Autowired
    private LeFundingRejectionReasonService leFundingRejectionReasonService;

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
                                      @RequestParam("status") String status,
                                      @RequestParam(name = "redirect", required = false, defaultValue = "list") String redirect) {
        leFundingAdminService.updateFundingStatus(id, status);
        if ("detail".equals(redirect)) {
            return "redirect:/lifeedu/admin/funding/" + id;
        } else {
            return "redirect:/lifeedu/admin/funding";
        }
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
        // Add rejection reason to each funding item
        for (Map<String, Object> item : fundingList) {
            LeFundingDto funding = (LeFundingDto) item.get("funding");
            LeFundingRejectionReasonDto reasonDto = leFundingRejectionReasonService.getRejectionReasonByFundingId(funding.getId());
            item.put("rejectionReason", reasonDto != null ? reasonDto.getReason() : null);
        }
        List<Map<String, Object>> statusCountList = leFundingAdminService.countFundingByStatus();

        model.addAttribute("fundingList", fundingList);
        model.addAttribute("statusCountList", statusCountList);

        return "lifeedu/funding/admin/fundingAdmin";
    }

    @GetMapping("/statistics")
    public String fundingStatistics(@RequestParam(name = "month", required = false) String month,
            Model model, HttpSession session) {

        // 관리자 로그인 여부 체크
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            return "redirect:/portal/adminLoginPage?redirectUrl=/lifeedu/admin/funding/statistics";
        }
        if (month == null || month.isEmpty()) {
            LocalDate now = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
            month = now.format(formatter); // 현재 월 기본값
        }
        // 월별 펀딩 수
        int totalFunding = leFundingAdminService.countTotalFundingByMonth(month);

        // 성공률, 상태, 카테고리 통계 (월 기준)
        Map<String, Object> successRateMap = leFundingAdminService.getFundingSuccessRateByMonth(month);
        List<Map<String, Object>> statusCount = leFundingAdminService.countFundingByStatusByMonth(month);
        List<Map<String, Object>> categoryCount = leFundingAdminService.countFundingByCategoryByMonth(month);

        // 모델에 담기
        model.addAttribute("totalFunding", totalFunding);
        model.addAttribute("categoryCount", categoryCount);
        model.addAttribute("successRateMap", successRateMap);
        model.addAttribute("statusCount", statusCount);
        model.addAttribute("month", month);

        return "lifeedu/funding/admin/fundingStatistics";
    }

    // 반려 사유 등록 처리
    @PostMapping("/rejectReason")
    public String rejectFundingWithReason(@RequestParam("fundingId") int fundingId,
                                          @RequestParam("reason") String reason,
                                          @RequestParam(name = "redirect", required = false, defaultValue = "list") String redirect) {
        LeFundingRejectionReasonDto leFundingRejectionReasonDto = new LeFundingRejectionReasonDto();
        leFundingRejectionReasonDto.setFundingId(fundingId);
        leFundingRejectionReasonDto.setReason(reason);

        leFundingRejectionReasonService.insertRejectionReason(leFundingRejectionReasonDto);
        leFundingAdminService.updateFundingStatus(fundingId, "REJECTED");

        if ("detail".equals(redirect)) {
            return "redirect:/lifeedu/admin/funding/" + fundingId;
        } else {
            return "redirect:/lifeedu/admin/funding";
        }
    }

}

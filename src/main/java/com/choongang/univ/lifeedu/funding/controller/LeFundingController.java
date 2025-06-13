package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/lifeedu/funding")
public class LeFundingController {

    @Autowired
    private LeFundingService leFundingService;

    // 0. 메인 페이지 - 최근, 인기, 오픈예정 모두 포함 (경로: /funding/fundingMain)
    @RequestMapping("/fundingMain")
    public String showFundingMain(Model model) {
    List<Map<String, Object>> recentList = leFundingService.getRecentFundingList();
    List<Map<String, Object>> popularList = leFundingService.getTop3PopularFunding();
    List<Map<String, Object>> upcomingList = leFundingService.getUpcomingFundingList();

    model.addAttribute("recentList", recentList);
    model.addAttribute("popularList", popularList);
    model.addAttribute("upcomingList", upcomingList);

    return "lifeedu/funding/fundingMain";  // ← 이 html에서 세 리스트를 탭이나 구역별로 출력
}

    // 1. 최근 펀딩
    @RequestMapping("/recent")
    public String showRecentFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getRecentFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 2. 인기 펀딩 Top3
    @RequestMapping("/popular")
    public String showTop3PopularFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getTop3PopularFunding();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 3. 오픈 예정 펀딩
    @RequestMapping("/upcoming")
    public String showUpcomingFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getUpcomingFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 4. 펀딩 상세
    @RequestMapping("/detail/{fundingId}")
    public String showFundingDetail(@PathVariable("fundingId") int fundingId, Model model) {
        LeFundingDto funding = leFundingService.getFundingDetailById(fundingId);
        int participantCount = leFundingService.getParticipantCountByFundingId(fundingId);
        String studentName = leFundingService.getStudentNameByFundingId(fundingId);
        String categoryLabel = leFundingService.getCategoryLabelByFundingId(fundingId);

        model.addAttribute("funding", funding);
        model.addAttribute("participantCount", participantCount);
        model.addAttribute("studentName", studentName);
        model.addAttribute("categoryLabel", categoryLabel);
        return "lifeedu/funding/fundingDetail";
    }

    // 5. 키워드 검색
    @RequestMapping(value = "/fundingSearch")
    public String searchFunding(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
    List<Map<String, Object>> fundingList = List.of();

    if (keyword != null && !keyword.trim().isEmpty()) {
        fundingList = leFundingService.getFundingListByKeyword(keyword);
    }

    model.addAttribute("fundingList", fundingList);
    return "lifeedu/funding/fundingSearch";
}

    // 6. 마이페이지용 펀딩 리스트
    @RequestMapping("/mypage")
    public String mypage(HttpSession session, Model model) {
    ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

    if (exRelationDto == null) {
        // 로그인 안 되어 있으면 로그인 페이지로 이동
        return "redirect:/portal/auth/login/exRelationLoginPage";
    }

    // 로그인 되어 있으면 마이페이지 데이터 조회
    int relationId = exRelationDto.getId();  // 또는 getRelationId()
    List<Map<String, Object>> myFundingList = leFundingService.getFundingListByStudentId(relationId);

    model.addAttribute("myFundingList", myFundingList);
    return "lifeedu/myPage/myPageMain";
    }

    // 펀딩 작성하기
    @RequestMapping("/fundingProposalForm")
    public String writeFundingProposal(){
        return "/lifeedu/funding/fundingProposalForm";
    }
}

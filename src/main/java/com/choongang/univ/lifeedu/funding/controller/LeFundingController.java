package com.choongang.univ.lifeedu.funding.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingNewsService;
import com.choongang.univ.lifeedu.funding.service.LeFundingParticipantService;
import com.choongang.univ.lifeedu.funding.service.LeFundingService;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeFundingController {

    @Autowired
    private LeFundingService leFundingService;
    @Autowired
    private LeFundingNewsService leFundingNewsService;
    @Autowired
    private LeFundingParticipantService leFundingParticipantService;

    @RequestMapping("/funding")
    public String redirectToMain() {
        return "redirect:/exRelation/lifeEduStudent/funding/fundingMain";
    }

    // 0. 메인 페이지 - 최근, 인기, 오픈예정 모두 포함 (경로: /funding/fundingMain)
    @RequestMapping("/funding/fundingMain")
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
    @RequestMapping("/funding/recent")
    public String showRecentFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getRecentFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 2. 인기 펀딩 Top3
    @RequestMapping("/funding/popular")
    public String showTop3PopularFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getTop3PopularFunding();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 3. 오픈 예정 펀딩
    @RequestMapping("/funding/upcoming")
    public String showUpcomingFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getUpcomingFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 4. 펀딩 상세
    @RequestMapping("/funding/detail/{fundingId}")
    public String showFundingDetail(@PathVariable("fundingId") int fundingId, Model model) {
        LeFundingDto funding = leFundingService.getFundingDetailById(fundingId);
        int participantCount = leFundingService.getParticipantCountByFundingId(fundingId);
        String studentName = leFundingService.getStudentNameByFundingId(fundingId);
        String categoryLabel = leFundingService.getCategoryLabelByFundingId(fundingId);
        
        // 새소식 리스트
        List<Map<String, Object>> newsList = leFundingNewsService.getNewsListByFundingId(fundingId);
        // 참여자 리스트
        List<Map<String, Object>> participantList = leFundingParticipantService.getParticipantsByFundingId(fundingId);

        model.addAttribute("funding", funding);
        model.addAttribute("participantCount", participantCount);
        model.addAttribute("studentName", studentName);
        model.addAttribute("categoryLabel", categoryLabel);
        model.addAttribute("newsList", newsList);
        model.addAttribute("participantsList", participantList);
        
        return "lifeedu/funding/fundingDetail";
    }

    // 5. 키워드 검색
    @RequestMapping(value = "/funding/fundingSearch")
    public String searchFunding(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
    List<Map<String, Object>> fundingList = List.of();

    if (keyword != null && !keyword.trim().isEmpty()) {
        fundingList = leFundingService.getFundingListByKeyword(keyword);
    }

    model.addAttribute("fundingList", fundingList);
    return "lifeedu/funding/fundingSearch";
}

    // 6. 마이페이지용 펀딩 리스트
    @RequestMapping("/funding/mypage")
    public String mypage(HttpSession session, Model model) {
    ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

    if (exRelationDto == null) {
        // 로그leldfdfdfdfddfdfdfdfdaaaa인 안 되어 있으면 로그인 페이지로 이동
        return "le";
    }

    // 로그인 되어 있으면 마이페이지 데이터 조회
    int relationId = exRelationDto.getId();  // 또는 getRelationId()
    List<Map<String, Object>> myFundingList = leFundingService.getFundingListByStudentId(relationId);

    model.addAttribute("myFundingList", myFundingList);
    return "lifeedu/myPage/myPageMain";
    }

    // 펀딩 제안 폼 보여주기
    @GetMapping("/funding/fundingProposalForm")
    public String showFundingProposalForm(HttpSession session) {
        return "lifeedu/funding/fundingProposalForm";
    }

    // 펀딩 작성하기 
    @PostMapping("/funding/fundingProposalForm")
    public String writeFundingProposal(
        LeFundingDto leFundingDto,
        @RequestParam("thumbnailUrl") MultipartFile file,
        @RequestParam(value = "descImage", required = false) MultipartFile descImageFile,
        HttpSession session){
        // 로그인된 학생의 ID를 임시로 1로 설정 (테스트용)
        leFundingDto.setStudentId(1); // Temporary fixed ID for testing

        // 초기 상태는 SUBMITTED로 설정
        leFundingDto.setStatus("SUBMITTED");

        // 등록 시각 자동 설정
        leFundingDto.setCreatedAt(LocalDateTime.now());

        // 등록
        leFundingService.writeFunding(leFundingDto, file, descImageFile);

        // 등록 후 메인으로 리다이렉트
        return "redirect:/exRelation/lifeEduStudent/funding";
    }


}

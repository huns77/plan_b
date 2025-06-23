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

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingImageDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingParticipantDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingCommentService;
import com.choongang.univ.lifeedu.funding.service.LeFundingMyPageService;
import com.choongang.univ.lifeedu.funding.service.LeFundingNewsService;
import com.choongang.univ.lifeedu.funding.service.LeFundingParticipantService;
import com.choongang.univ.lifeedu.funding.service.LeFundingQnaService;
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
    @Autowired
    private LeFundingCommentService leFundingCommentService;
    @Autowired
    private LeFundingQnaService leFundingQnaService;
    @Autowired
    private LeFundingMyPageService leFundingMyPageService;

    @RequestMapping("/funding")
    public String redirectToMain() {
        return "redirect:/exRelation/lifeEduStudent/funding/fundingMain";
    }

    // 0. 메인 페이지 - 최근, 인기, 오픈예정 모두 포함 (경로: /funding/fundingMain)
    @RequestMapping("/funding/fundingMain")
    public String showFundingMain(Model model, HttpSession session) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage"; // 로그인 안 되어 있으면 로그인 페이지로 이동
        }

        int relationId = exRelationDto.getId();
        LeStudentDto studentInfo = leFundingMyPageService.getStudentByRelationId(relationId);
        model.addAttribute("sessionLeStudentDto", studentInfo); // ✔ sidebar에서 사용하는 변수로 등록

        List<Map<String, Object>> recentList = leFundingService.getRecentFundingList();
        List<Map<String, Object>> popularList = leFundingService.getTop3PopularFunding();
        List<Map<String, Object>> upcomingList = leFundingService.getUpcomingFundingList();
        model.addAttribute("recentList", recentList);
        model.addAttribute("popularList", popularList);
        model.addAttribute("upcomingList", upcomingList);

        return "lifeedu/funding/fundingMain"; // ← 이 html에서 세 리스트를 탭이나 구역별로 출력
    }

    // 최근 펀딩
    @RequestMapping("/funding/recent")
    public String showRecentFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getRecentFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 인기 펀딩 Top3
    @RequestMapping("/funding/popular")
    public String showTop3PopularFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getTop3PopularFunding();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 오픈 예정 펀딩
    @RequestMapping("/funding/upcoming")
    public String showUpcomingFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getUpcomingFundingList();
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingMain";
    }

    // 펀딩 상세
    @RequestMapping("/funding/detail/{fundingId}")
    public String showFundingDetail(@PathVariable("fundingId") int fundingId, Model model, HttpSession session) {

        LeFundingDto funding = leFundingService.getFundingDetailById(fundingId);
        int participantCount = leFundingService.getParticipantCountByFundingId(fundingId);
        String studentName = leFundingService.getStudentNameByFundingId(fundingId);
        String categoryLabel = leFundingService.getCategoryLabelByFundingId(fundingId);
        List<LeFundingImageDto> images = leFundingService.getFundingImagesByFundingId(fundingId);

        // 새소식 리스트
        List<Map<String, Object>> newsList = leFundingNewsService.getNewsListByFundingId(fundingId);
        // 참여자 리스트
        List<Map<String, Object>> participantList = leFundingParticipantService.getParticipantsByFundingId(fundingId);
        // 응원 댓글 리스트
        List<Map<String, Object>> commentList = leFundingCommentService.getFundingComments(fundingId);
        // Q&A 리스트
        List<Map<String, Object>> qnaList = leFundingQnaService.getQnaListByFundingId(fundingId);

        // 펀딩 참여 여부 확인
        ExRelationDto loginInfo = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (loginInfo != null) {
            LeStudentDto studentInfo = leFundingMyPageService.getStudentByRelationId(loginInfo.getId());
            model.addAttribute("sessionLeStudentDto", studentInfo);
        }
        boolean alreadyParticipated = false;
        if (loginInfo != null) {
            alreadyParticipated = leFundingParticipantService.isStudentParticipated(fundingId, loginInfo.getId());
        }
        model.addAttribute("alreadyParticipated", alreadyParticipated);
        model.addAttribute("images", images);
        model.addAttribute("funding", funding);
        model.addAttribute("participantCount", participantCount);
        model.addAttribute("studentName", studentName);
        model.addAttribute("categoryLabel", categoryLabel);
        model.addAttribute("newsList", newsList);
        model.addAttribute("participantsList", participantList);
        model.addAttribute("commentList", commentList);
        model.addAttribute("qnaList", qnaList);

        return "lifeedu/funding/fundingDetail";
    }

    // 키워드 검색
    @RequestMapping(value = "/funding/fundingSearch")
    public String searchFunding(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Map<String, Object>> fundingList = List.of();

        if (keyword != null && !keyword.trim().isEmpty()) {
            fundingList = leFundingService.getFundingListByKeyword(keyword);
        }

        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/fundingSearch";
    }


    // 펀딩 제안 폼 보여주기
    @GetMapping("/funding/fundingProposalForm")
    public String showFundingProposalForm(HttpSession session, Model model) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";
        }

        int studentId = exRelationDto.getId();
        LeFundingDto dto = new LeFundingDto();
        dto.setStudentId(studentId);

        LeStudentDto studentDto = leFundingMyPageService.getStudentByRelationId(studentId);
        String studentName = studentDto.getName();
    

        model.addAttribute("studentName", studentName);
        model.addAttribute("leFundingDto", dto);
        return "lifeedu/funding/fundingProposalForm";
    }

    // 펀딩 작성하기
    @PostMapping("/funding/save")
    public String writeFundingProposal(
            LeFundingDto leFundingDto,
            @RequestParam(value = "thumbnailFile", required = false) MultipartFile thumbnailFile,
            @RequestParam(value = "images", required = false) List<MultipartFile> images,
            HttpSession session) {

        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelationDto != null) {
            leFundingDto.setStudentId(exRelationDto.getId());
        } else {
            return "portal/auth/login/exRelationLoginPage";
        }

        leFundingDto.setStatus("APPROVED");
        leFundingDto.setCreatedAt(LocalDateTime.now());

        leFundingService.writeFunding(leFundingDto, thumbnailFile, images);

        return "redirect:/exRelation/lifeEduStudent/funding/fundingMain";
    }

    // 펀딩 참여 처리
    @PostMapping("/funding/toggleParticipation")
    public String toggleFundingParticipation(@RequestParam("fundingId") int fundingId, HttpSession session) {
        ExRelationDto loginInfo = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (loginInfo == null) {
            return "portal/auth/login/exRelationLoginPage";
        }

        int studentId = loginInfo.getId();
        boolean alreadyParticipated = leFundingParticipantService.isStudentParticipated(fundingId, studentId);

        if (alreadyParticipated) {
            // 참여 취소 처리
            leFundingParticipantService.cancelParticipation(fundingId, studentId);
        } else {
            // 참여 처리
            LeFundingParticipantDto dto = new LeFundingParticipantDto();
            dto.setFundingId(fundingId);
            dto.setStudentId(studentId);
            leFundingParticipantService.participate(dto);
        }

        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + fundingId;
    }

}

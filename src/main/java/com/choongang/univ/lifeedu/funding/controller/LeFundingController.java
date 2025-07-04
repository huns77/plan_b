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

    // 메인 페이지 - 최근, 인기, 오픈예정 모두 포함 (경로: /funding/fundingMain)
    @RequestMapping("/funding/fundingMain")
    public String showFundingMain(Model model) {
        List<Map<String, Object>> recentList = leFundingService.getRecentFundingList();
        List<Map<String, Object>> popularList = leFundingService.getTop3PopularFunding();
        List<Map<String, Object>> upcomingList = leFundingService.getUpcomingFundingList();
        List<Map<String, Object>> closedList = leFundingService.getClosedFundingList();
        // --- 펀딩 상태 업데이트 로직 ---
        // 각 리스트의 funding 오브젝트에 대해 상태 자동 갱신
        updateFundingStatusInList(recentList);
        updateFundingStatusInList(popularList);
        updateFundingStatusInList(upcomingList);
        updateFundingStatusInList(closedList);
        model.addAttribute("recentList", recentList);
        model.addAttribute("popularList", popularList);
        model.addAttribute("upcomingList", upcomingList);
        model.addAttribute("closedList", closedList);
        return "lifeedu/funding/fundingMain"; // ← 이 html에서 네 리스트를 탭이나 구역별로 출력
    }

    // 각 리스트의 funding 오브젝트에 대해 상태 자동 갱신
    private void updateFundingStatusInList(List<Map<String, Object>> fundingList) {
    if (fundingList == null) return;
    for (Map<String, Object> map : fundingList) {
        Object obj = map.get("funding");
        if (obj instanceof LeFundingDto funding) {
            leFundingService.updateFundingStatusIfNeeded(funding); 
        }
    }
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

    // 종료 된 펀딩
    @RequestMapping("/funding/closed")
    public String showClosedFunding(Model model) {
        List<Map<String, Object>> fundingList = leFundingService.getClosedFundingList();
        model.addAttribute("closedList", fundingList);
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

        // --- 펀딩 상태 업데이트 로직 ---
        if (funding != null) {
            leFundingService.updateFundingStatusIfNeeded(funding);
            // DEBUG: 펀딩 상태 출력
            System.out.println("펀딩 상태: " + funding.getStatus());
        }

        // 새소식 리스트
        List<Map<String, Object>> newsList = leFundingNewsService.getNewsListByFundingId(fundingId);
        // 참여자 리스트
        List<Map<String, Object>> participantList = leFundingParticipantService.getParticipantsByFundingId(fundingId);
        // 응원 댓글 리스트
        List<Map<String, Object>> commentList = leFundingCommentService.getFundingComments(fundingId);
        // Q&A 리스트
        List<Map<String, Object>> qnaList = leFundingQnaService.getQnaListByFundingId(fundingId);

        // 펀딩 참여 여부 확인
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        LeStudentDto studentInfo = null;
        if (sessionLeStudentDto != null) {
            int relationId = sessionLeStudentDto.getRelationId();
            studentInfo = leFundingMyPageService.getStudentByRelationId(relationId);
            model.addAttribute("sessionLeStudentDto", studentInfo);
            boolean alreadyParticipated = leFundingParticipantService.isStudentParticipated(fundingId,
                    sessionLeStudentDto.getId());
            model.addAttribute("alreadyParticipated", alreadyParticipated);
        } else {
            model.addAttribute("alreadyParticipated", false);
        }
        // Always add sessionLeStudentDto for template access (may be null)
        model.addAttribute("sessionLeStudentDto", studentInfo);

        // 날짜 상태 판단
        java.time.LocalDate today = java.time.LocalDate.now();
        boolean isBeforeOpenDate = false;
        boolean isClosed = false;
        if (funding != null) {
            java.time.LocalDate openDate = funding.getOpenDate();
            java.time.LocalDate closeDate = funding.getCloseDate();
            if (openDate != null) {
                isBeforeOpenDate = today.isBefore(openDate);
            }
            // 펀딩 종료 여부는 closeDate 기준으로 오늘이 종료일 이후면 true
            if (closeDate != null) {
                isClosed = !today.isBefore(closeDate.plusDays(1)); // today >= closeDate+1 → today > closeDate
            }
        }

        model.addAttribute("today", today);
        model.addAttribute("isBeforeOpenDate", isBeforeOpenDate);
        model.addAttribute("isClosed", isClosed);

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

    // 키워드 검색 (필터 + 정렬 포함)
    @RequestMapping(value = "/funding/fundingSearch")
    public String searchFunding(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "sort", required = false) String sort,
            Model model) {
        // null 방지 처리
        keyword = (keyword == null) ? "" : keyword;
        category = (category == null) ? "" : category;
        status = (status == null) ? "" : status;
        sort = (sort == null) ? "recent" : sort;

        List<String> statusList = null;
        // status가 CLOSED인 경우, CLOSED_SUCCESS와 CLOSED_FAIL 모두를 포함하도록 처리
        if ("CLOSED".equals(status)) {
        statusList = List.of("CLOSED_SUCCESS", "CLOSED_FAIL");
    } else if ("".equals(status) || "전체".equals(status)) {
        // 전체일 때 SUBMITTED, REJECTED 제외
        statusList = List.of("APPROVED", "OPENED", "CLOSED_SUCCESS", "CLOSED_FAIL");
    }

        List<Map<String, Object>> fundingList = leFundingService.getFundingListByKeyword(keyword, category, status, statusList, sort);


        model.addAttribute("fundingList", fundingList);
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("status", status);
        model.addAttribute("sort", sort);

        return "lifeedu/funding/fundingSearch";
    }

    // 펀딩 작성 페이지
    @GetMapping("/funding/fundingProposalForm")
    public String showFundingProposalForm(HttpSession session, Model model) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");

        // ✅ 세션에 로그인 정보가 들어있는지 확인
        System.out.println("[DEBUG] session.getAttribute(\"leStudentLoginInfo\") = " + sessionLeStudentDto);

        if (sessionLeStudentDto == null) {
            System.out.println("[DEBUG] 세션에 로그인 정보 없음. 로그인 페이지로 리다이렉트.");
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/fundingProposalForm";
        }

        int studentId = sessionLeStudentDto.getId();
        System.out.println("[DEBUG] 로그인된 studentId = " + studentId);
        int relationId = sessionLeStudentDto.getRelationId();

        LeFundingDto dto = new LeFundingDto();
        dto.setStudentId(studentId);

        LeStudentDto studentDto = leFundingMyPageService.getStudentByRelationId(relationId);
        System.out.println("[DEBUG] leFundingMyPageService.getStudentByRelationId() 반환값 = " + studentDto);

        if (studentDto == null) {
            System.out.println("[DEBUG] studentDto가 null입니다. 다시 로그인 필요.");
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/fundingProposalForm";
        }

        String studentName = studentDto.getName();
        System.out.println("[DEBUG] studentDto.getName() = " + studentName);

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

        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/fundingProposalForm";
        }

        // null이 아니니까 이제 안전하게 getId() 사용 가능
        leFundingDto.setStudentId(sessionLeStudentDto.getId());

        leFundingDto.setStatus("SUBMITTED");
        leFundingDto.setCreatedAt(LocalDateTime.now());

        leFundingService.writeFunding(leFundingDto, thumbnailFile, images);

        return "redirect:/exRelation/lifeEduStudent/funding/fundingMain";
    }

    // 펀딩 참여 처리
    @PostMapping("/funding/toggleParticipation")
    public String toggleFundingParticipation(@RequestParam("fundingId") int fundingId, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/detail/"
                    + fundingId;
        }

        int studentId = sessionLeStudentDto.getId();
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

    // 펀딩 수정 폼 이동
    @GetMapping("/funding/edit/{fundingId}")
    public String showFundingEditForm(@PathVariable("fundingId") int fundingId, HttpSession session, Model model) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/edit/" + fundingId;
        }

        LeFundingDto fundingDto = leFundingService.getFundingDetailById(fundingId);
        if (fundingDto == null || fundingDto.getStudentId() != sessionLeStudentDto.getId()) {
            return "redirect:/exRelation/lifeEduStudent/funding/fundingMain";
        }

        List<LeFundingImageDto> imageList = leFundingService.getFundingImagesByFundingId(fundingId);
        LeStudentDto studentDto = leFundingMyPageService.getStudentByRelationId(sessionLeStudentDto.getRelationId());

        model.addAttribute("leFundingDto", fundingDto);
        model.addAttribute("images", imageList);
        model.addAttribute("studentName", studentDto.getName());
        model.addAttribute("editMode", true);
        return "lifeedu/funding/fundingProposalForm";
    }

    // 펀딩 수정 요청 처리
    @PostMapping("/funding/update")
    public String updateFunding(
            LeFundingDto leFundingDto,
            @RequestParam(value = "thumbnailFile", required = false) MultipartFile thumbnailFile,
            @RequestParam(value = "images", required = false) List<MultipartFile> images,
            HttpSession session) {

        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/fundingMain";
        }

        leFundingDto.setStudentId(sessionLeStudentDto.getId());
        leFundingService.updateFunding(leFundingDto, thumbnailFile, images);

        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingDto.getId();
    }
    

}

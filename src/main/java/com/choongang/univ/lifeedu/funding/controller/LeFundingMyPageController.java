package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingCommentService;
import com.choongang.univ.lifeedu.funding.service.LeFundingMyPageService;
import com.choongang.univ.lifeedu.funding.service.LeFundingQnaService;
import com.choongang.univ.lifeedu.funding.service.LeFundingRejectionReasonService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent/funding")
public class LeFundingMyPageController {

    @Autowired
    private LeFundingMyPageService leFundingMyPageService;
    @Autowired
    private LeFundingCommentService leFundingCommentService;
    @Autowired
    private LeFundingQnaService leFundingQnaService;
    @Autowired
    private LeFundingRejectionReasonService leFundingRejectionReasonService;

    @RequestMapping("myPageMain")
    public String myPageMain(HttpSession session, Model model) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/funding/myPageMain";
        }

        int relationId = sessionLeStudentDto.getRelationId();
        // 디버깅 로그

        LeStudentDto studentInfo = leFundingMyPageService.getStudentByRelationId(relationId);

        // Retrieve rejection reasons for this relationId
       // 반려사유 조회
       
       List<Map<String, Object>> myRejectionReasons = leFundingRejectionReasonService.getRejectionReasonListByRelationId(relationId);
       List<Map<String, Object>> myProposalList = leFundingMyPageService.getFundingListByRelationId(relationId);
       List<Map<String, Object>> myParticipatedList = leFundingMyPageService.getParticipatedFundingList(relationId);
       List<Map<String, Object>> myComments =leFundingCommentService.getMyFundingComments(relationId);
       List<Map<String, Object>> myQna = leFundingQnaService.getMyFundingQna(relationId);
       
        model.addAttribute("myRejectionReasons", myRejectionReasons);
        model.addAttribute("sessionLeStudentDto", studentInfo); // ✔ sidebar에서 사용하는 변수로 등록
        model.addAttribute("studentInfo", studentInfo);
        model.addAttribute("myProposalList", myProposalList);
        model.addAttribute("myParticipatedList", myParticipatedList);
        model.addAttribute("myComments", myComments);
        model.addAttribute("myQna", myQna);

        return "lifeedu/funding/myPage/myPageMain";

    }
}

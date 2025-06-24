package com.choongang.univ.lifeedu.funding.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingMyPageService;
import com.choongang.univ.portal.dto.ExRelationDto;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeFundingMyPageController {



    @Autowired
    private LeFundingMyPageService leFundingMyPageService;

    @RequestMapping("myPageMain")
    public String myPageMain(HttpSession session, Model model ){
        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage?redirectUrl=/exRelation/lifeEduStudent/myPageMain";
        } 
        
        int relationId = sessionLeStudentDto.getId();

        LeStudentDto studentInfo = leFundingMyPageService.getStudentByRelationId(relationId);

        List<Map<String, Object>> myProposalList = leFundingMyPageService.getFundingListByRelationId(relationId);
        List<Map<String, Object>> myParticipatedList = leFundingMyPageService.getParticipatedFundingList(relationId);
        // List<Map<String, Object>> myComments = leFundingMyPageService.getMyFundingComments(relationId);
        // List<Map<String, Object>> myQna = leFundingMyPageService.getMyFundingQna(relationId);
    
        model.addAttribute("sessionLeStudentDto", studentInfo);  // ✔ sidebar에서 사용하는 변수로 등록
        model.addAttribute("studentInfo", studentInfo);
        model.addAttribute("myProposalList", myProposalList);
        model.addAttribute("myParticipatedList", myParticipatedList);
        // model.addAttribute("myComments", myComments);
        // model.addAttribute("myQna", myQna);

        return "lifeedu/funding/myPage/myPageMain";
        
    }
}

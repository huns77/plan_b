package com.choongang.univ.lifeedu.funding.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;


import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

import com.choongang.univ.lifeedu.funding.dto.LeFundingQnaDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingQnaService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;

@Controller
@RequestMapping("/exRelation/lifeEduStudent/funding/qna")
public class LeFundingQnaController {

    @Autowired
    private LeFundingQnaService leFundingQnaService;


    /** ✅ Q2. Q&A 질문 작성 */
    @PostMapping("/insert")
    public String insertQnaQuestion(LeFundingQnaDto leFundingQnaDto, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto != null) {
            leFundingQnaDto.setStudentId(sessionLeStudentDto.getId());
        }
        leFundingQnaService.insertQnaQuestion(leFundingQnaDto);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingQnaDto.getFundingId();
    }

    /** ✅ Q3. Q&A 질문 삭제 */
    @PostMapping("/deleteQuestion")
    public String deleteQnaQuestion(@RequestParam("id") int id, @RequestParam("fundingId") int fundingId, HttpSession session, LeFundingQnaDto leFundingQnaDto) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto != null) {
            leFundingQnaDto.setStudentId(sessionLeStudentDto.getId());
        }
        leFundingQnaService.deleteQnaQuestion(id);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + fundingId;
    }

    /** ✅ Q4. Q&A 답변 삭제 */
    @PostMapping("/deleteAnswer")
    public String deleteQnaAnswer(@RequestParam("id") int id, @RequestParam("fundingId") int fundingId, HttpSession session, LeFundingQnaDto leFundingQnaDto) {
         LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto != null) {
            leFundingQnaDto.setStudentId(sessionLeStudentDto.getId());
        }
        leFundingQnaService.deleteQnaAnswer(id);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + fundingId;
    }

    /** ✅ Q5. Q&A 답변 등록 */
    @PostMapping("/answer")
    public String insertQnaAnswer(LeFundingQnaDto leFundingQnaDto, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto != null) {
            leFundingQnaDto.setStudentId(sessionLeStudentDto.getId());
        }
        leFundingQnaService.insertQnaAnswer(leFundingQnaDto);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingQnaDto.getFundingId();
    }

    /** ✅ Q6. Q&A 답변 삭제 (작성자용) */
    @PostMapping("/deleteAnswerByAuthor")
    public String deleteQnaAnswerByAuthor(@RequestParam("id") int id, @RequestParam("fundingId") int fundingId, HttpSession session, LeFundingQnaDto leFundingQnaDto) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto != null) {
            leFundingQnaDto.setStudentId(sessionLeStudentDto.getId());
        }
        leFundingQnaService.deleteQnaAnswer(id);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + fundingId;
    }
    
}

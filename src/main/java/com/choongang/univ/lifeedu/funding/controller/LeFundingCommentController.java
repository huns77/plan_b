package com.choongang.univ.lifeedu.funding.controller;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingCommentDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingCommentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/exRelation/lifeEduStudent/funding/comments")
public class LeFundingCommentController {

    @Autowired
    private LeFundingCommentService leFundingCommentService;

    // 댓글 등록
    @RequestMapping("/insert")
    public String insertFundingComment(LeFundingCommentDto commentDto, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        commentDto.setStudentId(sessionLeStudentDto.getId());
        leFundingCommentService.insertFundingComment(commentDto);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + commentDto.getFundingId();
    }

    // 댓글 수정
    @RequestMapping("/update")
    public String updateFundingComment(LeFundingCommentDto commentDto, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        LeFundingCommentDto leFundingCommentDto = leFundingCommentService.getFundingCommentById(commentDto.getId());
        if (leFundingCommentDto.getStudentId() != sessionLeStudentDto.getId()) {
            return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingCommentDto.getFundingId();
        }
        leFundingCommentService.updateFundingComment(commentDto);
        // Preserve editCommentId in redirect URL
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingCommentDto.getFundingId() + "?editCommentId=" + commentDto.getId();
    }

    // 댓글 삭제
    @RequestMapping("/delete/{id}")
    public String deleteFundingComment(@PathVariable("id") int id, HttpSession session) {
        LeStudentDto sessionLeStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");
        if (sessionLeStudentDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        LeFundingCommentDto leFundingCommentDto = leFundingCommentService.getFundingCommentById(id);
        if (leFundingCommentDto.getStudentId() != sessionLeStudentDto.getId()) {
            return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingCommentDto.getFundingId();
        }
        leFundingCommentService.deleteFundingComment(id);
        return "redirect:/exRelation/lifeEduStudent/funding/detail/" + leFundingCommentDto.getFundingId();
    }

    
}

package com.choongang.univ.internship.group.recruit.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.recruit.service.RecruitCommentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
public class RecruitCommentController {
    


    @Autowired
    private RecruitCommentServiceImpl recruitCommentServiceImpl;

    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session,@ModelAttribute CommentDto params) {

        StudentDto sessionStudentInfo = (StudentDto)session.getAttribute("sessionStudentInfo");
        if(sessionStudentInfo == null) {
            return "redirect:/portal/auth/login/studentLoginPage";
        }
        params.setStudentId(sessionStudentInfo.getId());
        recruitCommentServiceImpl.writeComment(params);
        return "redirect:internship/group/recruit/readRecruitArticlePage?id=" + params.getGroupId();
    }

    @RequestMapping("deleteCommentProcess")
    public String deleteCommentProcess(@RequestParam("id") int id,@RequestParam("groupId") int groupId) {
        recruitCommentServiceImpl.deleteComment(id);
        return "redirect:internship/group/recruit/readRecruitArticlePage?id=" + groupId;
    }

    @RequestMapping("editComment")
    @ResponseBody
    public Map<String,Object> editComment(
        @RequestParam("id") int id,
        @RequestParam("content") String content,
        HttpSession session
    ) {
        Map<String,Object> result = new HashMap<>();

        StudentDto studentDto = (StudentDto) session.getAttribute("sessionStudentInfo");
        CommentDto commentDto = recruitCommentServiceImpl.getComment(id);

        if(commentDto == null || studentDto == null || studentDto.getId() != commentDto.getStudentId()) {
            result.put("success", false);
            result.put("message", "권한이 없습니다.");
            return result;
        }

        commentDto.setContent(content);
        recruitCommentServiceImpl.editComment(commentDto);

        result.put("success", true);
        result.put("message", "수정 완료.");
        result.put("content",content);
        return result;

    }                                                                                             



}

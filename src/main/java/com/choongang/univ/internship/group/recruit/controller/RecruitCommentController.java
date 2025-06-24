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

@RequestMapping("internship/group/recruit")
@Controller
public class RecruitCommentController {

    @Autowired
    private RecruitCommentServiceImpl recruitCommentServiceImpl;

    
    
    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session,@ModelAttribute CommentDto params) {

        StudentDto sessionStudentInfo = (StudentDto)session.getAttribute("studentLoginInfo");
        if(sessionStudentInfo == null) {
            System.out.println("[DEBUG] 세션 정보 없음! 로그인 페이지로 리다이렉트");
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }
        params.setStudentId(sessionStudentInfo.getId());
        recruitCommentServiceImpl.writeComment(params);
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + params.getGroupId();
    }
    // 댓글 삭제 (만약 로그인 안했거나 댓글이 없거나 댓글 쓴 유저와 현제 유저와 다르다면 댓글 삭제 불가)
    @RequestMapping("deleteCommentProcess")
    public String deleteCommentProcess(@RequestParam("id") int id,@RequestParam("groupId") int groupId, HttpSession session) {

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        CommentDto commentDto = recruitCommentServiceImpl.getComment(id);
        if(studentDto == null ||commentDto == null|| studentDto.getId() != commentDto.getStudentId()) {
             return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + groupId;
        }
        recruitCommentServiceImpl.deleteComment(id);
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + groupId;
    }

    // 댓글 수정 ajax 버전
    @RequestMapping("editComment")
    @ResponseBody
    public Map<String,Object> editComment(
        @RequestParam("id") int id,
        @RequestParam("content") String content,
        HttpSession session
    ) {
        Map<String,Object> result = new HashMap<>();

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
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

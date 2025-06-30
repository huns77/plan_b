package com.choongang.univ.internship.group.internal.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.choongang.univ.internship.group.dto.GroupPrivateCommentDto;
import com.choongang.univ.internship.group.internal.Service.InternalCommentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/group/internal")
@Controller
public class InternalCommentController {

    @Autowired
    private InternalCommentServiceImpl internalCommentServiceImpl;

    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session,@ModelAttribute GroupPrivateCommentDto params,@RequestParam("groupPrivateBoardId") int groupPrivateBoardId) {
        
        StudentDto sessionStudentInfo = (StudentDto)session.getAttribute("studentLoginInfo");
            if(sessionStudentInfo == null) {
                System.out.println("[DEBUG] 세션 정보 없음! 로그인 페이지로 리다이렉트");
                return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";     
        }
        params.setStudentId(sessionStudentInfo.getId());
        internalCommentServiceImpl.writeComment(params);
        System.out.println("DEBUG 댓글 작성 groupPrivateBoardId: " + params.getGroupPrivateBoardId());
        return "redirect:/internship/group/internal/readGroupArticlePage?id=" + groupPrivateBoardId;
    }

        @RequestMapping("deleteCommentProcess")
        public String deleteCommentProcess(
            @RequestParam("id") int id,
            @RequestParam("groupPrivateBoardId") int groupPrivateBoardId,
            @RequestParam("groupId") int groupId,  
            HttpSession session
        ) {
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            GroupPrivateCommentDto groupPrivateCommentDto = internalCommentServiceImpl.getComment(id);
            if (studentDto == null || groupPrivateCommentDto == null || studentDto.getId() != groupPrivateCommentDto.getStudentId()) {
                return "redirect:/internship/group/internal/readGroupArticlePage?id=" + groupPrivateBoardId;
            }
            internalCommentServiceImpl.deleteComment(id);
            return "redirect:/internship/group/internal/readGroupArticlePage?id=" + groupPrivateBoardId;
        }

        // 댓글 수정 ajax 버전
    @RequestMapping("editComment")
    @ResponseBody
    public Map<String,Object> editComment(
        @RequestParam("id") int id,
        @RequestParam("content") String content,
        @RequestParam("groupId") int groupId, 
        HttpSession session
    ) {
        Map<String,Object> result = new HashMap<>();

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        GroupPrivateCommentDto groupPrivateCommentDto = internalCommentServiceImpl.getComment(id);

        if(groupPrivateCommentDto == null || studentDto == null || studentDto.getId() != groupPrivateCommentDto.getStudentId()) {
            result.put("success", false);
            result.put("message", "권한이 없습니다.");
            return result;
        }

        groupPrivateCommentDto.setContent(content);
        internalCommentServiceImpl.editComment(groupPrivateCommentDto);

        result.put("success", true);
        result.put("message", "수정 완료.");
        result.put("content",content);
        return result;

    }           

}

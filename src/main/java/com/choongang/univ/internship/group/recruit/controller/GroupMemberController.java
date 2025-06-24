package com.choongang.univ.internship.group.recruit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.internship.group.recruit.service.GroupMemberServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/group/recruit")
public class GroupMemberController {

    @Autowired
    public GroupMemberServiceImpl groupMemberServiceImpl;

    @RequestMapping("joinGroupMember")
    public String joinGroupMember(@RequestParam("groupId") int groupId ,HttpSession session,RedirectAttributes redirectAttributes) {

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            if(studentDto == null) {
                return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";          }
            
            try {
                groupMemberServiceImpl.joinMemberAtGroup(groupId, studentDto.getId());
                redirectAttributes.addFlashAttribute("message", "그룹 가입 완료");
            } catch (RuntimeException e) {
                redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            }

        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + groupId;
    }

    @RequestMapping("leaveGroupMember")
    public String leaveGroupMember(@RequestParam("groupId") int groupId,HttpSession session,RedirectAttributes redirectAttributes) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            if(studentDto == null)
                return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + groupId;

                try {
                    groupMemberServiceImpl.leaveMemberAtGroup(groupId, studentDto.getId());
                    redirectAttributes.addFlashAttribute("message", "그룹 탈퇴 완료");
                } catch (Exception e) {
                     redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
                }
            
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + groupId;
    }
}

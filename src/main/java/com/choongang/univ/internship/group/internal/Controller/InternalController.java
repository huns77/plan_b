package com.choongang.univ.internship.group.internal.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.group.internal.Service.InternalServiceImpl;
import com.choongang.univ.internship.group.recruit.service.GroupMemberServiceImpl;
import com.choongang.univ.internship.group.recruit.service.GroupServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/group/internal")
@Controller
public class InternalController {

    @Autowired
    private InternalServiceImpl internalServiceImpl;

    @Autowired
    private GroupServiceImpl groupServiceImpl;

    @Autowired
    private GroupMemberServiceImpl groupMemberServiceImpl;

    

    @RequestMapping("GroupList")
    public String GroupList(HttpSession session,Model model) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo"); 
        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage"; // 로그인 안됐으면 로그인 페이지로
        }
        int studentId = loginUser.getId();
        model.addAttribute("groupList", internalServiceImpl.getMyGroups(studentId));
        return "internship/group/internal/groupListPage";
    }


}

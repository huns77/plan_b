package com.choongang.univ.internship.group.internal.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.internal.Service.InternalBoardServiceImpl;
import com.choongang.univ.internship.group.internal.Service.InternalServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/group/internal")
@Controller
public class InternalController {

    @Autowired
    private InternalServiceImpl internalServiceImpl;
    @Autowired
    private InternalBoardServiceImpl internalBoardServiceImpl;
    

    @RequestMapping("groupListPage")
    public String groupListPage(HttpSession session,Model model) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo"); 
        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage"; // 로그인 안됐으면 로그인 페이지로
        }
        int studentId = loginUser.getId();
        List<GroupDto> groupList = internalServiceImpl.getMyGroups(studentId);

        // 가입한 그룹이 하나도 없을 경우 접근 제한 페이지로
        if (groupList == null || groupList.isEmpty()) {
            return "redirect:/internship/group/internal/accessDeniedPage";
        }
        model.addAttribute("groupList", internalServiceImpl.getMyGroups(studentId));
        return "internship/group/internal/groupListPage";
    }

    @RequestMapping("groupMainPage")
    public String groupMainPage(@RequestParam ("groupId") int groupId, Model model,HttpSession session) {
        Map<String,Object> groupInfo = internalServiceImpl.getGroupInfo(groupId);
        List<Map<String,Object>> memberList = internalServiceImpl.getGroupMemberList(groupId);
        List<Map<String,Object>> latestArticleList = internalServiceImpl.getLatestArticleByGroupId(groupId);

        model.addAttribute("groupInfo", groupInfo);
        model.addAttribute("memberList", memberList);
        model.addAttribute("latestArticleList", latestArticleList);

        return "internship/group/internal/groupMainPage";
    }


}

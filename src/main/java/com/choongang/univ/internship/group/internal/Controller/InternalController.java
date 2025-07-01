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
    public String groupListPage(HttpSession session, Model model) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo"); 
        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }

        int studentId = loginUser.getId();
        System.out.println(">> 로그인한 학생 ID: " + studentId);
        List<GroupDto> groupList = internalServiceImpl.getMyGroups(studentId);
        System.out.println(">> groupList is null? " + (groupList == null));

        if (groupList == null || groupList.isEmpty()) {
            model.addAttribute("errorMessage", "가입한 그룹이 없습니다.");
            return "internship/group/internal/accessDeniedPage";
        }

        groupList.removeIf(g ->
            g == null || g.getId() == 0 ||
            g.getGroupName() == null ||
            g.getTitle() == null ||
            g.getCreatedAt() == null
        );

        if (groupList.isEmpty()) {
            model.addAttribute("errorMessage", "유효한 그룹이 없습니다.");
            return "internship/group/internal/accessDeniedPage";
        }

        model.addAttribute("groupList", groupList);
        return "internship/group/internal/groupListPage";
    }

    @RequestMapping("groupMainPage")
    public String groupMainPage(
        @RequestParam("groupId") int groupId,
        @RequestParam(name = "page", defaultValue = "1") int page,
        @RequestParam(name = "pageSize", defaultValue = "10") int pageSize,  
        Model model,
        HttpSession session
    ) {

        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = 10;

    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
    if (loginUser == null) {
        return "redirect:/portal/studentLoginPage?redirectUrl=/internship/group/internal/groupListPage";
    }        

        // 그룹 기본 정보, 멤버 정보
        Map<String,Object> groupInfo = internalServiceImpl.getGroupInfo(groupId);
        List<Map<String,Object>> memberList = internalServiceImpl.getGroupMemberList(groupId);

        // 게시글 페이징 처리
        int totalArticleCount = internalBoardServiceImpl.getGroupArticleCount(groupId);
        int totalPage = (int) Math.ceil((double) totalArticleCount / pageSize);
        int offset = (page - 1) * pageSize;

        if (offset < 0) offset = 0;

        List<Map<String, Object>> groupArticleList = internalBoardServiceImpl.getGroupArticleListPaging(groupId, offset, pageSize);

        model.addAttribute("groupInfo", groupInfo);
        model.addAttribute("memberList", memberList);
        model.addAttribute("groupArticleList", groupArticleList);
        model.addAttribute("totalArticleCount", totalArticleCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("groupId", groupId);

        return "internship/group/internal/groupMainPage";
    }


}

package com.choongang.univ.internship.group.internal.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.HtmlUtils;

import com.choongang.univ.internship.group.dto.GroupPrivateBoardDto;
import com.choongang.univ.internship.group.internal.Service.InternalBoardServiceImpl;
import com.choongang.univ.internship.group.internal.Service.InternalCommentServiceImpl;
import com.choongang.univ.internship.group.internal.Service.InternalServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/group/internal")
@Controller
public class InternalBoardController {
    
    @Autowired
    private InternalBoardServiceImpl internalBoardServiceImpl;

    @Autowired
    private InternalServiceImpl internalServiceImpl;

    @Autowired
    private InternalCommentServiceImpl internalCommentServiceImpl;
    

    // 그룹 게시판 접근 체크
    @RequestMapping("checkGroupBoard")
    public String checkGroupBoard(@RequestParam("groupId") int groupId, HttpSession session,Model model) {
        StudentDto loginUser = (StudentDto)session.getAttribute("studentLoginInfo");
        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage";        
    }

        // 1. 권한(멤버) 체크
        boolean isMember = internalServiceImpl.isGroupMember(groupId, loginUser.getId());
        if (!isMember) {
            model.addAttribute("errorMessage", "이 그룹에 소속된 인원만 접근할 수 있습니다.");
            return "internship/group/internal/accessDeniedPage";
        }    

        // 2. 리스트 없음 

        // 3. 오케이 
        List<GroupPrivateBoardDto> postList = internalBoardServiceImpl.getPostsByGroupId(groupId);
        model.addAttribute("postList", postList);
        
        return "internship/group/internal/groupMainPage";
}
    // 그룹 게시판
    @RequestMapping("groupArticlePage")
    public String groupArticle(@RequestParam("groupId") int groupId,Model model) {
        List<Map<String,Object>> groupArticleList = internalBoardServiceImpl.getGroupArticleList(groupId);
        int totalArticleCount = groupArticleList.size();
        model.addAttribute("groupArticleList", groupArticleList);
        model.addAttribute("totalArticleCount", totalArticleCount);
        model.addAttribute("groupId", groupId);
        return "internship/group/internal/groupArticlePage";
    }
    
    // 그룹 게시글 쓰기
    @RequestMapping("writeGroupArticlePage")
    public String writeGroupArticlePage(@RequestParam("groupId") int groupId, Model model) {
        GroupPrivateBoardDto groupPrivateBoardDto = new GroupPrivateBoardDto();
        groupPrivateBoardDto.setGroupId(groupId);

        model.addAttribute("groupPrivateBoardDto", groupPrivateBoardDto);
        return "internship/group/internal/writeGroupArticlePage";
    }

    // 그룹 게시글 작성 진행
    @RequestMapping("writeGroupArticleProcess")
    public String writeGroupArticleProcess(HttpSession session,@ModelAttribute GroupPrivateBoardDto params) {
        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
         if(sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }       
        params.setStudentId(sessionStudentDto.getId());
        internalBoardServiceImpl.writeGroupArticle(params);

        return "redirect:/internship/group/internal/groupArticlePage?groupId=" + params.getGroupId();
    }

    //그룸 게시글 열람
    @RequestMapping("readGroupArticlePage")
    public String readGroupArticlePage(HttpSession session, Model model, @RequestParam("id") int id) {

        Map<String,Object> groupArticleData = internalBoardServiceImpl.getGroupArticle(id);
        GroupPrivateBoardDto groupPrivateBoardDto = (GroupPrivateBoardDto)groupArticleData.get("groupPrivateBoardDto");

        String content = groupPrivateBoardDto.getContent();
        int studentId = groupPrivateBoardDto.getStudentId();
        String studentName = internalBoardServiceImpl.getStudentNameById(studentId);
        content = HtmlUtils.htmlEscape(content);
        content = content.replaceAll("\n", "<br>");
        groupPrivateBoardDto.setContent(content);
        //댓글
        List<Map<String,Object>> commentList = internalCommentServiceImpl.getCommentListWithStudent(groupPrivateBoardDto.getId());
        
        model.addAttribute("groupArticleData", groupArticleData);
        model.addAttribute("commentList", commentList);
        model.addAttribute("groupPrivateBoardDto", groupPrivateBoardDto);

        return "internship/group/internal/readGroupArticlePage";
    }

    @RequestMapping("deleteGroupArticlePage")
    public String deleteGroupArticlePage(@RequestParam("id") int id, @RequestParam("groupId") int groupId) {
        internalBoardServiceImpl.deleteBoardArticle(id);
        return "redirect:/internship/group/internal/groupArticlePage?groupId=" + groupId;
    }

    @RequestMapping("updateGroupArticlePage")
    public String updateGroupArticlePage(Model model, @RequestParam("id") int id, @RequestParam("groupId") int groupId) {
        
        Map<String,Object> groupData = internalBoardServiceImpl.getGroupArticle(id);
        GroupPrivateBoardDto groupPrivateBoardDto = (GroupPrivateBoardDto)groupData.get("groupPrivateBoardDto");
        model.addAttribute("groupPrivateBoardDto", groupPrivateBoardDto);
        model.addAttribute("idEdit", true);
        return "internship/group/internal/updateGroupArticlePage";
    }

    @RequestMapping("updateGroupArticleProcess")
    public String updateGroupArticleProcess(@ModelAttribute GroupPrivateBoardDto params) {
        internalBoardServiceImpl.updateGroupArticle(params);
        return "redirect:/internship/group/internal/groupArticlePage?groupId=" + params.getGroupId();
    }

}

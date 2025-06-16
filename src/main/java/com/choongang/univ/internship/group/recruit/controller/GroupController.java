package com.choongang.univ.internship.group.recruit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.HtmlUtils;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.dto.PracticeCategoryDto;
import com.choongang.univ.internship.group.recruit.service.GroupMemberServiceImpl;
import com.choongang.univ.internship.group.recruit.service.GroupServiceImpl;
import com.choongang.univ.internship.group.recruit.service.PracticeCategoryServiceImpl;
import com.choongang.univ.internship.group.recruit.service.RecruitCommentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/group/recruit")
@Controller
public class GroupController {

    @Autowired
    private GroupServiceImpl groupService;
    @Autowired
    private GroupMemberServiceImpl groupMemberServiceImpl;
    @Autowired
    private PracticeCategoryServiceImpl practiceCategoryService;

    @Autowired
    private RecruitCommentServiceImpl recruitCommentServiceImpl;

    //단체실습 모집글 페이지
    @RequestMapping("recruitArticlePage")
    public String createRecruitArticle(Model model) {
        List<Map<String,Object>> recruitArticleList = groupService.getRecruitArticleList();
        int totalArticleCount = recruitArticleList.size();
        model.addAttribute("recruitArticleList", recruitArticleList);
        model.addAttribute("totalArticleCount", totalArticleCount);
        return "internship/group/recruit/recruitArticlePage";
    }
    
    //모집글 작성 페이지
    @RequestMapping("writeRecruitArticlePage")
    public String writeRecruitArticlePage(Model model) {
        List<PracticeCategoryDto> practiceCategoryList = practiceCategoryService.getAllCategory();
        model.addAttribute("practiceCategoryList", practiceCategoryList);
        return "internship/group/recruit/writeRecruitArticlePage";
    }

    // 모집글 등록중...
    @RequestMapping("writeRecruitArticleProcess")
    public String writeRecruitArticleProcess(HttpSession session, @ModelAttribute GroupDto params) {
        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }
        params.setStudentId(sessionStudentDto.getId());
        groupService.writeRecruitArticle(params);
        
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

    //모집글 열람 페이지
    @RequestMapping("readRecruitArticlePage")
    public String readRecruitArticlePage(HttpSession session, Model model, @RequestParam("id") int id) {
 
        Map<String,Object> recruitArticleData = groupService.getRecruitArticle(id);
        GroupDto groupDto = (GroupDto)recruitArticleData.get("groupDto");

        // HTML 줄바꿈 처리
        String content = groupDto.getContent();
        content = HtmlUtils.htmlEscape(content);
        content = content.replaceAll("\n", "<br>");
        groupDto.setContent(content);

        // 로그인 정보 가져오기
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

           // 기본 값들
            boolean isWriter = false;
            boolean isAlreadyMember = false;
            boolean isFull = false;
            boolean isOverLimit = false;   // 3개 이상 가입 불가
            boolean isNotLoggedIn = false;
            
        if (loginUser == null) {
            isNotLoggedIn = true;
        } else {
            int loginStudentId = loginUser.getId();
           
            isWriter = (groupDto.getStudentId() == loginStudentId);
           
            isAlreadyMember = groupMemberServiceImpl.isGroupMember(groupDto.getId(), loginStudentId);
            int currentMemberCount = groupMemberServiceImpl.countMemberInGroup(groupDto.getId());
            
            isFull = (currentMemberCount >= groupDto.getMaxMember());
            int myGroupCount = groupMemberServiceImpl.countGroupByStudentId(loginStudentId);
            
            isOverLimit = (myGroupCount >= 3);
        }

        recruitArticleData.put("isWriter", isWriter);
        recruitArticleData.put("isAlreadyMember", isAlreadyMember);
        recruitArticleData.put("isFull", isFull);
        recruitArticleData.put("isOverLimit", isOverLimit);
        recruitArticleData.put("isNotLoggedIn", isNotLoggedIn);

        List<Map<String,Object>> commentList = recruitCommentServiceImpl.getCommentListWithStudent(groupDto.getId());
        
        model.addAttribute("recruitArticleData", recruitArticleData);
        model.addAttribute("commentList", commentList);
        return "internship/group/recruit/readRecruitArticlePage";
    }

    //모집글 삭제하자
    @PostMapping("deleteRecruitArticleProcess")
    public String deleteRecruitArticleProcess(@RequestParam("id") int id) {
        groupService.deleteRecruitArticle(id);
        
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

    //모집글 수정하자
    @RequestMapping("updateRecruitArticlePage")
    public String updateRecruitArticlePage(Model model, @RequestParam("id") int id) {
        
        Map<String,Object> groupData = groupService.getRecruitArticle(id);
        model.addAttribute("groupData", groupData);

        return "internship/group/recruit/updateRecruitArticlePage";
    }
    //모집글 수정 진행
    @RequestMapping("updateRecruitArticleProcess")
    public String updateArticleProcess(@ModelAttribute GroupDto params) {
        groupService.updateRecruitArticle(params);
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + params.getId();
    }

    

}

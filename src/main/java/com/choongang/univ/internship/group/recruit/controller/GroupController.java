package com.choongang.univ.internship.group.recruit.controller;

import java.time.LocalDateTime;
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
 

    @RequestMapping("recruitArticlePage")
    public String recruitArticlePage(
    @RequestParam(name = "page", defaultValue = "1") int page,
    @RequestParam(name = "pageSize", defaultValue = "10") int pageSize,   
        Model model
    ) {

        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = 10;        

        int totalArticleCount = groupService.getTotalCount();    // 전체 글 수
        int totalPage = (int) Math.ceil((double)totalArticleCount / pageSize);
        int offset = (page - 1) * pageSize;
        if (offset < 0) offset = 0;        

        List<Map<String,Object>> recruitArticleList = groupService.getRecruitArticleListPaging(offset, pageSize);

        model.addAttribute("recruitArticleList", recruitArticleList);
        model.addAttribute("totalArticleCount", totalArticleCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("pageSize", pageSize);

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
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }
        params.setCreatedAt(LocalDateTime.now());
        params.setStudentId(sessionStudentDto.getId());
        groupService.writeRecruitArticle(params);
        
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

                                                                                                                                                                                                                                                                                                               

    //모집글 삭제하자
    @PostMapping("deleteRecruitArticleProcess")
    public String deleteRecruitArticleProcess(HttpSession session,@RequestParam("id") int id) {
        StudentDto studentLogin = (StudentDto) session.getAttribute("studentLoginInfo");
        Object adminLogin = session.getAttribute("adminLoginInfo"); 

        boolean isWriter = false;
        if (studentLogin != null) {
            isWriter = groupService.isWriter(studentLogin.getId(), id);  // 작성자인지 확인하는 서비스 메서드 필요
        }

        if (isWriter || adminLogin != null) {
        groupService.deleteRecruitArticle(id);
        }    
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

    //모집글 수정하자
    @RequestMapping("updateRecruitArticlePage")
    public String updateRecruitArticlePage(Model model, @RequestParam("id") int id) {
        
        Map<String,Object> groupData = groupService.getRecruitArticle(id);
        GroupDto groupDto = (GroupDto) groupData.get("groupDto");
        model.addAttribute("groupDto", groupDto);

        List<PracticeCategoryDto> practiceCategoryList = practiceCategoryService.getAllCategory();
        model.addAttribute("groupDto", groupDto);
        model.addAttribute("practiceCategoryList", practiceCategoryList);
        model.addAttribute("isEdit", true); // 수정 모드임을 뷰에 알림

        return "internship/group/recruit/updateRecruitArticlePage";
    }
    //모집글 수정 진행
    @RequestMapping("updateRecruitArticleProcess")
    public String updateArticleProcess(@ModelAttribute GroupDto params) {
        groupService.updateRecruitArticle(params);
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=" + params.getId();
    }

    

}

package com.choongang.univ.internship.mentoring.admin.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringMatchingDto;
import com.choongang.univ.internship.mentoring.student.service.MentoringService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/mentoring/admin")
public class MentoringAdminController {
    @Autowired
    private MentoringService mentoringService;

    // 게시글 관리 페이지
    @RequestMapping("manageArticle")
    public String manageArticle(HttpSession session) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        return "internship/mentoring/admin/manageArticle";
    }

    // 관리자용 '멘토구해요' 
    @RequestMapping("findMentorListPageForAdmin")
    public String findMentorListPageForAdmin(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String, Object>> dataList = mentoringService.getMentorArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        // 관리자용에서도 학생 페이지 구조와 맞추기 위해 추가
        model.addAttribute("matching", new ArrayList<InternshipMentoringMatchingDto>()); // 빈 리스트
        model.addAttribute("loginUserInfoId", -1); // 관리자이므로 어떤 글도 직접 작성하지 않음

        // 관리자 전용 HTML로 이동
        return "internship/mentoring/admin/findMentorListPageForAdmin";
    }

    // 멘티구해요 글 목록 (관리자용)
    @RequestMapping("findMenteeListPageForAdmin")
    public String findMenteeListPageForAdmin(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String, Object>> dataList = mentoringService.getMenteeArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        model.addAttribute("matching", new ArrayList<InternshipMentoringMatchingDto>());
        model.addAttribute("loginUserInfoId", -1); // 관리자 ID가 아니기 때문에 일치할 일이 없음

        return "internship/mentoring/admin/findMenteeListPageForAdmin";
    }

    // 멘티구해요 - 특정 글 삭제
    @RequestMapping("cancleMatchingRequestInFindMentee")
    public String cancleMatchingRequestInFindMentee(@ModelAttribute InternshipMentoringMatchingDto params) {

        mentoringService.cancleMatchingRequest(params);

        return "redirect:/internship/mentoring/student/findMenteeListPageForAdmin";
    }

    // 멘토구해요 - 특정 글 삭제
    @RequestMapping("cancleMatchingRequestInFindMentor")
    public String cancleMatchingRequestInFindMentor(@ModelAttribute InternshipMentoringMatchingDto params) {

        mentoringService.cancleMatchingRequest(params);

        return "redirect:/internship/mentoring/student/findMentorListPageForAdmin";
    }

}
package com.choongang.univ.internship.mentoring.admin.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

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

    // 멘토구해요 글 목록 (관리자용)
    @RequestMapping("findMentorListPageForAdmin")
    public String findMentorListPageForAdmin(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String,Object>> dataList = mentoringService.getMentorArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        return "internship/mentoring/admin/findMentorListPageForAdmin";
    }

    // 멘티구해요 글 목록 (관리자용)
    @RequestMapping("findMenteeListPageForAdmin")
    public String findMenteeListPageForAdmin(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String,Object>> dataList = mentoringService.getMenteeArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        return "internship/mentoring/admin/findMenteeListPageForAdmin";
    }

    
    // 멘토구해요 - 특정 글 삭제 
    @RequestMapping("cancelMatchingRequestInFindMentee")
    public String cancelMatchingRequestInFindMentee(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String,Object>> dataList = mentoringService.getMenteeArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        return "internship/mentoring/admin/findMenteeListPageForAdmin";
    }

    // 멘토구해요 - 특정 글 삭제 
    @RequestMapping("cancelMatchingRequestInFindMentor")
    public String cancelMatchingRequestInFindMentor(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String,Object>> dataList = mentoringService.getMenteeArticleListForAdmin();
        model.addAttribute("dataList", dataList);

        return "internship/mentoring/admin/findMenteeListPageForAdmin";
    }

}
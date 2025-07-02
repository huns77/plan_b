package com.choongang.univ.internship.mentoring.admin.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDeleteArticleDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringMatchingDto;
import com.choongang.univ.internship.mentoring.student.service.MentoringService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/mentoring/admin")
public class MentoringAdminController {
    @Autowired
    private MentoringService mentoringService;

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

    // 관리자용 '멘티구해요'
    @RequestMapping("findMenteeListPageForAdmin")
    public String findMenteeListPageForAdmin(HttpSession session, Model model) {

        AdministrationDto adminSession = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminSession == null) {
            return "redirect:/portal/adminLoginPage";
        }

        List<Map<String, Object>> dataList = mentoringService.getMenteeArticleListForAdmin(); // 새 메서드
        model.addAttribute("dataList", dataList);

        model.addAttribute("matching", new ArrayList<InternshipMentoringMatchingDto>());
        model.addAttribute("loginUserInfoId", -1); // 관리자이므로 작성자 없음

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

    @PostMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("mentoringId") int mentoringId,
            @RequestParam("administraterId") int adminId,
            @RequestParam("deleteReason") String deleteReason,
            @RequestParam(value = "redirectTo", required = false, defaultValue = "mentor") String redirectTo) {
        mentoringService.markMentoringAsDeleted(mentoringId);

        InternshipMentoringDeleteArticleDto deleteDto = new InternshipMentoringDeleteArticleDto();
        deleteDto.setMentoringId(mentoringId);
        deleteDto.setAdministraterId(adminId);
        deleteDto.setDeleteReason(deleteReason);
        deleteDto.setCreatedAt(LocalDateTime.now());

        mentoringService.insertDeleteReason(deleteDto);

        if ("mentee".equals(redirectTo)) {
            return "redirect:/internship/mentoring/admin/findMenteeListPageForAdmin";
        }
        return "redirect:/internship/mentoring/admin/findMentorListPageForAdmin";
    }

    @GetMapping("/mentoring/admin/deletedArticleList")
    public String findDeletedMentorListPage(Model model) {
        List<AdministrationDto> dataList = mentoringService.findDeletedMentorArticleList(); // 삭제된 글만 가져옴
        model.addAttribute("dataList", dataList);
        return "internship/admin/deletedMentorListPage";
    }
 
    @GetMapping("deletedMentorListPage")
    public String deletedMentorListPage(Model model) {
        List<Map<String, Object>> dataList = mentoringService.getDeletedMentoringList("mentee");
        model.addAttribute("dataList", dataList);
        return "internship/mentoring/admin/deletedMentorListPage";
    }

    @GetMapping("deletedMenteeListPage")
    public String deletedMenteeListPage(Model model) {
        List<Map<String, Object>> dataList = mentoringService.getDeletedMentoringList("mentor"); // ✅ 수정
        model.addAttribute("dataList", dataList);
        return "internship/mentoring/admin/deletedMenteeListPage";
    }

}
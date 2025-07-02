package com.choongang.univ.job.idea.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;
import com.choongang.univ.job.idea.service.AdminNoticeServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("job/idea/admin")
@Controller
public class AdminNoticeController {

    @Autowired
    private AdminNoticeServiceImpl adminNoticeService;

    // ✅ 관리자 메인 페이지 이동
    @RequestMapping("/main")
    public String adminMainPage() {
        return "/admin/job/main";
    }

    // ✅ 공지사항 목록 조회
    @RequestMapping("noticeList")
    public String noticeList(Model model) {
        List<AdminNoticeDto> noticeList = adminNoticeService.selectNoticeList();
        model.addAttribute("noticeList", noticeList);
        model.addAttribute("currentMenu", "noticeList");
        return "job/idea/adminPage/noticeList"; // template 경로 ()
    }

    // ✅ 공지사항 상세 조회
    @RequestMapping("noticeDetail")
    public String noticeDetail(@RequestParam("noticeId") int noticeId, Model model) {
        AdminNoticeDto notice = adminNoticeService.selectNoticeById(noticeId);
        model.addAttribute("notice", notice);
        return "job/idea/adminPage/noticeDetail";
    }

    // ✅ 공지사항 작성 페이지 이동
    @RequestMapping("noticeWrite")
    public String noticeWritePage() {
        return "job/idea/adminPage/noticeWrite";
    }

    // ✅ 공지사항 등록 처리
    @RequestMapping("noticeInsert")
    public String insertNotice(HttpSession session, AdminNoticeDto adminNoticeDto) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        // 로그인 안되어있으면 로그인페이지로 이동
        if(administrationDto == null) {
            return "redirect:/portal/adminLoginPage?redirectUrl=/job/idea/admin/notice/write";
        }
        adminNoticeService.insertNotice(adminNoticeDto);
        return "redirect:/job/idea/admin/noticeList";
    }

    // ✅ 공지사항 수정 페이지 이동
    @RequestMapping("noticeEdit")
    public String noticeEditPage(@RequestParam("noticeId") int noticeId, Model model) {
        AdminNoticeDto notice = adminNoticeService.selectNoticeById(noticeId);
        model.addAttribute("notice", notice);
        return "job/idea/adminPage/noticeEdit";
    }

    // ✅ 공지사항 수정 처리
    @RequestMapping("noticeUpdate")
    public String updateNotice(AdminNoticeDto adminNoticeDto) {
        adminNoticeService.updateNotice(adminNoticeDto);
        return "redirect:/job/idea/admin/noticeList";
    }

    // ✅ 공지사항 삭제 처리
    @RequestMapping("noticeDelete")
    public String deleteNotice(@RequestParam("noticeId") int noticeId) {
        adminNoticeService.deleteNotice(noticeId);
        return "redirect:/job/idea/admin/noticeList";
}
}   
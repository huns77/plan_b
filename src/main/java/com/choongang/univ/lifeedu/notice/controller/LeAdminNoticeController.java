package com.choongang.univ.lifeedu.notice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeCommentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.service.LeAdminNoticeService;
import com.choongang.univ.lifeedu.notice.service.LeNoticeService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/lifeEduStudent")
public class LeAdminNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;
    @Autowired
    private LeAdminNoticeService leAdminNoticeService;

    // 공지사항 목록 보기 - 관리자
    @RequestMapping("adminNotice")   //공지사항mainPage
    public String adminNotice(Model model) {

        List<Map<String, Object>> dataList = leNoticeService.getLeNoticeList();
        model.addAttribute("dataList", dataList);

        return "lifeedu/notice/admin/adminNoticePage"; //html 파일명
    }

    // // 공지사항 상세 보기 작성자 vs 학생
    // @RequestMapping("readNotice")
    // public String resolveNoticePage(@RequestParam("id") int id, HttpSession session) {
    //     String userType = (String) session.getAttribute("userType");

    //     if("lestudent".equals(userType)) {
    //         // 학생이면
    //         return "redirect:/admin/lifeEduStudent/readLeNoticePage?id=" + id;
    //     } else {
    //         // 작성자면
    //         return "redirect:/admin/lifeEduStudent/readNoticePage?id=" + id;
    //     }
    // }

    // 공지사항 상세 보기 - 관리자
    @RequestMapping("adminReadNoticePage")
    public String adminReadNoticePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> adminNoticeData = leNoticeService.getLeNotice(id);
        model.addAttribute("adminNoticeData", adminNoticeData);

        return "lifeedu/notice/admin/adminReadNoticePage";
    }

    // 공지사항 작성 페이지 -> 작성자
    @RequestMapping("writeNoticePage")
    public String writeNoticePage() {

        return "lifeedu/notice/admin/writeNoticePage";
    }

    // 공지사항 작성 처리 - 관리자
    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(
        @ModelAttribute LeNoticeDto params, 
        @RequestParam(value="isFixed", required = false) String isFixed) {
            // required = false 해두면 없어도 오류안나게 하는것..
        params.setIsFixed(isFixed != null);
        
        leNoticeService.writeNotice(params);
        // System.out.println(params);
        // System.out.println(isFixed);

        return "redirect:/admin/lifeEduStudent/adminNotice";
    }

    // 공지사항 삭제 처리
    @RequestMapping("deleteNoticeProcess")
    public String deleteNoticeProcess(@RequestParam("id") int id) {

        leAdminNoticeService.deleteLeNotice(id);

        return "redirect:/admin/lifeEduStudent/adminNotice";
    }

    // 공지사항 수정 페이지
    @RequestMapping("updateNoticePage")
    public String updateNoticeById(Model model, @RequestParam("id") int id) {

        Map<String, Object> adminNoticeData = leNoticeService.getLeNotice(id);
        model.addAttribute("adminNoticeData", adminNoticeData);

        return "lifeedu/notice/admin/updateNoticePage";
    }

    // 공지사항 수정 처리
    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(@ModelAttribute LeNoticeDto params) {

        leAdminNoticeService.updateLeNotice(params);

        return "redirect:/admin/lifeEduStudent/adminReadNoticePage?id=" + params.getId();
    }

    // 댓글 작성.. - 학생, 관리자
    @RequestMapping("writeNoticeCommentProcess")
    public String writeNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
        leAdminNoticeService.writeNoticeComment(params);
        
        return "lifeedu/notice/admin/adminReadNoticePage";
    }

    // 댓글 삭제.. - 작성자(학생), 관리자
    @RequestMapping("deleteNoticeComment")
    public String deleteNoticeComment(@RequestParam("id")int id) {

        leAdminNoticeService.deleteNoticeComment(id);

        return "redirect:/admin/lifeEduStudent/adminReadNotice";
    }

    // // 모든 댓글 삭제 - 관리자
    // @RequestMapping("deleteNoticeCommentEvery")
    // public String deleteNoticeCommentEvery(@RequestParam("id")int id) {

        // leAdminNoticeService.deleteNoticeCommentEvery(id);

    //     return "redirect:/admin/lifeEduStudent/readNotice";
    // }
    
    // 댓글 수정 - 작성자(학생), 관리자
    @RequestMapping("updateNoticeComment")
    public String updateNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
        leAdminNoticeService.updateNoticeComment(params);

        return "redirect:/admin/lifeEduStudent/adminReadNotice?id=" + params.getId();
    }

}

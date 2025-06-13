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
import com.choongang.univ.lifeedu.notice.service.LeNoticeService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;

    // 공지사항 목록 보기 - 관리자
    @RequestMapping("adminNotice")   //공지사항mainPage
    public String adminNotice(Model model) {

        List<Map<String, Object>> dataList = leNoticeService.getLeNoticeList();
        model.addAttribute("dataList", dataList);

        return "lifeedu/notice/admin/adminNoticePage"; //html 파일명
    }

    // 공지사항 목록 보기 - 학생
    @RequestMapping("notice")   //공지사항mainPage
    public String notice(Model model) {

        List<Map<String, Object>> dataList = leNoticeService.getLeNoticeList();
        model.addAttribute("dataList", dataList);

        return "lifeedu/notice/noticePage"; //html 파일명
    }

    // // 공지사항 상세 보기 작성자 vs 학생
    // @RequestMapping("readNotice")
    // public String resolveNoticePage(@RequestParam("id") int id, HttpSession session) {
    //     String userType = (String) session.getAttribute("userType");

    //     if("lestudent".equals(userType)) {
    //         // 학생이면
    //         return "redirect:/exRelation/lifeEduStudent/readLeNoticePage?id=" + id;
    //     } else {
    //         // 작성자면
    //         return "redirect:/exRelation/lifeEduStudent/readNoticePage?id=" + id;
    //     }
    // }

    // 공지사항 상세 보기 - 작성자
    @RequestMapping("readNoticePage")
    public String readNoticePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> noticeData = leNoticeService.getLeNotice(id);
        model.addAttribute("noticeData", noticeData);

        return "lifeedu/notice/admin/readNoticePage";
    }

    // 공지사항 상세보기 - 학생
    @RequestMapping("readLeNoticePage")
    public String readLeNoticePage(HttpSession session, Model model, @RequestParam("id") int id) {

        Map<String, Object> leNoticeData = leNoticeService.getLeNotice(id);
        // 대학교의 학생불러옴.. 나중에 수정할것
        // StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        model.addAttribute("leNoticeData", leNoticeData);

        return "lifeedu/notice/readLeNoticePage";
    }

    // 공지사항 작성 페이지 -> 작성자
    @RequestMapping("writeNoticePage")
    public String writeNoticePage() {

        return "lifeedu/notice/admin/writeNoticePage";
    }

    // 공지사항 작성 처리
    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(
        @ModelAttribute LeNoticeDto params, 
        @RequestParam(value="isFixed", required = false) String isFixed) {
            // required = false 해두면 없어도 오류안나게 하는것..
        leNoticeService.writeNotice(params);

        return "redirect:/exRelation/lifeEduStudent/notice";
    }

    // 공지사항 삭제 처리
    @RequestMapping("deleteNoticeProcess")
    public String deleteNoticeProcess(@RequestParam("id") int id) {

        leNoticeService.deleteLeNotice(id);

        return "redirect:/exRelation/lifeEduStudent/notice";
    }

    // 공지사항 수정 페이지
    @RequestMapping("updateNoticePage")
    public String updateNoticeById(Model model, @RequestParam("id") int id) {

        Map<String, Object> noticeData = leNoticeService.getLeNotice(id);
        model.addAttribute("noticeData", noticeData);

        return "lifeedu/notice/updateNoticePage";
    }

    // 공지사항 수정 처리
    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(@ModelAttribute LeNoticeDto params) {

        leNoticeService.updateLeNotice(params);

        return "redirect:/exRelation/lifeEduStudent/readNotice?id=" + params.getId();
    }

    // 댓글 작성.. - 학생, 관리자
    @RequestMapping("writeNoticeCommentProcess")
    public String writeNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
        leNoticeService.writeNoticeComment(params);
        
        return "lifeedu/notice/readLeNoticePage";
    }

    // 댓글 삭제.. - 작성자(학생), 관리자
    @RequestMapping("deleteNoticeComment")
    public String deleteNoticeComment(@RequestParam("id")int id) {

        leNoticeService.deleteNoticeComment(id);

        return "redirect:/exRelation/lifeEduStudent/readNotice";
    }

    // // 모든 댓글 삭제 - 관리자
    // @RequestMapping("deleteNoticeCommentEvery")
    // public String deleteNoticeCommentEvery(@RequestParam("id")int id) {

    //     leNoticeService.deleteNoticeCommentEvery(id);

    //     return "redirect:/exRelation/lifeEduStudent/readNotice";
    // }
    
    // 댓글 수정 - 작성자(학생), 관리자
    @RequestMapping("updateNoticeComment")
    public String updateNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
        leNoticeService.updateNoticeComment(params);

        return "redirect:/exRelation/lifeEduStudent/readNotice?id=" + params.getId();
    }

}

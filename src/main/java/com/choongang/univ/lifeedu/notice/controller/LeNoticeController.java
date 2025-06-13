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
import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.service.LeNoticeService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;

    // 공지사항 목록 보기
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

        return "lifeedu/notice/readNoticePage";
    }

    // 공지사항 상세보기 - 학생
    @RequestMapping("readLeNoticePage")
    public String readLeNoticePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> leNoticeData = leNoticeService.getLeNotice(id);
        model.addAttribute("leNoticeData", leNoticeData);

        return "lifeedu/notice/readLeNoticePage";
    }

    // 공지사항 작성 페이지 -> 작성자
    @RequestMapping("writeNoticePage")
    public String writeNoticePage() {

        return "lifeedu/notice/writeNoticePage";
    }

    // 공지사항 작성 처리
    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(
        @ModelAttribute LeNoticeDto params, 
        @RequestParam(value="isFixed", required = false) String isFixed) {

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

    // // 댓글... 작성?
    // @RequestMapping()
    // public String writeNoticeComment() {
    //     return "";
    // }


}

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

    // 공지사항 목록 보기 - 학생
    @RequestMapping("notice")   //공지사항mainPage
    public String notice(Model model, HttpSession session) {

        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

        // 로그인 안해도 가능하게
        if(sessionLeStudentDto != null) {
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        }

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
    //         return "redirect:/exRelation/lifeEduStudent/readNoticePage?id=" + id;
    //     } else {
    //         // 작성자면
    //         return "redirect:/admin/lifeEduStudent/adminReadNoticePage?id=" + id;
    //     }
    // }

    // 공지사항 상세보기 - 학생
    @RequestMapping("readNoticePage")
    public String readNoticePage(HttpSession session, Model model, @RequestParam("id") int id) {

        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

        // 로그인 안해도 가능함
        if(sessionLeStudentDto != null) {
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        }
        
        Map<String, Object> noticeData = leNoticeService.getLeNotice(id);
        // 대학교의 학생불러옴.. 나중에 수정할것
        // StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        model.addAttribute("noticeData", noticeData);

        return "lifeedu/notice/readNoticePage";
    }

    // 댓글 작성.. - 학생
    // @RequestMapping("writeNoticeCommentProcess")
    // public String writeNoticeComment(HttpSession session, Model model, @RequestParam("id") int id, @ModelAttribute LeNoticeCommentDto params) {

    //     LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

    //     // 로그인 안하면 불가능
    //     if(sessionLeStudentDto == null) {
    //        return "redirect:/exRelation/lifeEduStudent/readNoticePage?id=" + id; 
    //     }

    //     model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        
    //     leNoticeService.writeNoticeComment(params);
    //     List<Map<String, Object>> noticeData = leNoticeService.commentList(id); //노티스아이디로 받고싶은ㄴ데 파람이 이미 id라 여기서 막혔습니다 죄송합니다..
    //     // 대학교의 학생불러옴.. 나중에 수정할것
    //     // StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
    //      model.addAttribute("noticeData", noticeData);
    //     System.out.println(noticeData);
    //     return "lifeedu/notice/readNoticePage";
    // }

    // // 댓글 작성 - 관리자
    // @RequestMapping("writeNoticeCommentProcess")
    // public String writeNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
    //     leNoticeService.writeNoticeComment(params);
        
    //     return "lifeedu/notice/readNoticePage";
    // }

    // 댓글 삭제.. - 작성자(학생)
    // @RequestMapping("deleteNoticeComment")
    // public String deleteNoticeComment(@RequestParam("id")int id) {

    //     leNoticeService.deleteNoticeComment(id);

    //     return "redirect:/exRelation/lifeEduStudent/readNotice";
    // }

    // // 댓글 삭제 - 관리자
    // @RequestMapping("deleteNoticeComment")
    // public String deleteNoticeComment(@RequestParam("id")int id) {

    //     leNoticeService.deleteNoticeComment(id);

    //     return "redirect:/exRelation/lifeEduStudent/readNotice";
    // }

    // 댓글 수정 - 작성자(학생)
    // @RequestMapping("updateNoticeComment")
    // public String updateNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
    //     leNoticeService.updateNoticeComment(params);

    //     return "redirect:/exRelation/lifeEduStudent/readNotice?id=" + params.getId();
    // }

    // // 댓글 수정 - 관리자
    // @RequestMapping("updateNoticeComment")
    // public String updateNoticeComment(@ModelAttribute LeNoticeCommentDto params) {
        
    //     leNoticeService.updateNoticeComment(params);

    //     return "redirect:/exRelation/lifeEduStudent/readNotice?id=" + params.getId();
    // }

}

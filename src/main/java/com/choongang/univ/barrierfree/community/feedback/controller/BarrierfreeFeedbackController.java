package com.choongang.univ.barrierfree.community.feedback.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackAnswer;
import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.service.BarrierfreeFeedbackServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeFeedbackController {

    @Autowired
    private BarrierfreeFeedbackServiceImpl feedbackService;

    @RequestMapping("feedback")
    public String feedback(Model model,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord,
            HttpSession session) {

        // 세션에서 로그인된 사용자 정보 가져오기
        StudentDto loggedInStudent = (StudentDto) session.getAttribute("studentLoginInfo");

        int pageSize = 15;
        int offset = (page - 1) * pageSize;

        int totalCount = feedbackService.getFeedbackTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / (double) pageSize);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;

        List<Map<String, Object>> feedbackList = feedbackService.getFeedbackListPage(offset, pageSize, searchOption,
                searchWord);

        // 본인 작성글인지 여부를 판별하여 model에 추가
        for (Map<String, Object> feedbackMap : feedbackList) {
            BarrierfreeFeedbackDto feedbackDto = (BarrierfreeFeedbackDto) feedbackMap.get("feedbackDto");

            // 본인 글인지 확인
            boolean isOwnPost = loggedInStudent != null && feedbackDto.getStudentId() == loggedInStudent.getId();
            feedbackMap.put("isOwnPost", isOwnPost);
        }

        String searchQuery = "";
        if (searchOption != null)
            searchQuery += "&searchOption=" + searchOption;
        if (searchWord != null)
            searchQuery += "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);

        model.addAttribute("feedbackList", feedbackList);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("searchQuery", searchQuery);

        return "barrierfree/community/feedback/barrierfreeFeedback";
    }

    // 글쓰기
    @RequestMapping("writeFeedback")
    public String writeFeedback(HttpSession session) {
        // 세션에서 로그인 정보 확인
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        // 로그인되어 있지 않으면 로그인 페이지로 리다이렉트
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/feedback"; // 로그인 페이지 URL로 리다이렉트
        }
        return "barrierfree/community/feedback/writeFeedback";
    }

@RequestMapping("writeFeedbackProcess")
public String writeFeedbackProcess(
        HttpSession session,
        @ModelAttribute BarrierfreeFeedbackDto params,
        @RequestParam(value = "uploadFiles", required = false) List<MultipartFile> uploadFiles,
        @RequestParam(value = "isSecret", defaultValue = "0") int isSecret) {

    StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

    if (studentDto == null) {
        return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/feedback";
    }

    params.setStudentId(studentDto.getId());
    params.setIsSecret(isSecret);

    try {
        feedbackService.registerFeedbackWithAttachments(params, uploadFiles);
    } catch (Exception e) {
        e.printStackTrace(); // 로그 찍기
        return "redirect:/error"; // 안전하게 리다이렉트
    }

    return "redirect:/barrierFree/feedback";
}


    @RequestMapping("readFeedback")
    public String readFeedback(@RequestParam("id") int id, Model model, HttpSession session) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (student == null)
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/feedback";

        BarrierfreeFeedbackDto feedback = feedbackService.getFeedback(id);
        BarrierfreeFeedbackAnswer answer = feedbackService.getAnswerByFeedbackId(id);
        StudentDto studentName = feedbackService.getStudentById(feedback.getStudentId());

        BarrierfreeFeedbackDto prevFeedback = feedbackService.getPrevFeedback(id);
        BarrierfreeFeedbackDto nextFeedback = feedbackService.getNextFeedback(id);

        model.addAttribute("feedbackData", feedback);
        model.addAttribute("answer", answer);
        model.addAttribute("writerName", studentName != null ? studentName.getName() : "알 수 없음");
        model.addAttribute("prevFeedback", prevFeedback);
        model.addAttribute("nextFeedback", nextFeedback);

        return "barrierfree/community/feedback/readFeedback"; // 항상 학생용 페이지
    }

    @PostMapping("updateFeedback")
    public String updateFeedback(
            HttpSession session,
            @ModelAttribute BarrierfreeFeedbackDto dto,
            @RequestParam(value = "categoryId") int categoryId,
            @RequestParam(value = "isSecret", defaultValue = "0") int isSecret) {

        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        // 로그인된 학생이 없거나 작성자가 본인이 아닌 경우
        if (student == null || dto.getStudentId() != student.getId()) {
            return "redirect:/error";
        }

        // 추가된 항목 반영
        dto.setCategoryId(categoryId);
        dto.setIsSecret(isSecret);

        // 제목, 내용, 카테고리, 비밀글 여부 반영
        feedbackService.updateFeedbackTitleAndContent(dto);

        return "redirect:/barrierFree/readFeedback?id=" + dto.getId();
    }

    @PostMapping("deleteFeedback")
    public String deleteFeedback(@RequestParam("id") int id, HttpSession session) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        BarrierfreeFeedbackDto feedback = feedbackService.getFeedback(id);
        if (student == null || feedback == null || feedback.getStudentId() != student.getId()) {
            return "redirect:/error";
        }

        feedbackService.deleteFeedbackById(id);
        return "redirect:/barrierFree/feedback";
    }

}

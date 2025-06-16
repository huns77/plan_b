package com.choongang.univ.barrierfree.community.feedback.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.service.BarrierfreeFeedbackServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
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
            @RequestParam(value = "searchWord", required = false) String searchWord) {
        int pageSize = 10;
        int offset = (page - 1) * pageSize;

        int totalCount = feedbackService.getFeedbackTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / (double) pageSize);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;

        List<Map<String, Object>> feedbackList = feedbackService.getFeedbackListPage(offset, pageSize, searchOption, searchWord);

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
    public String writeFeedback() {
        return "barrierFree/community/feedback/writeFeedback";
    }

    @RequestMapping("writeFeedbackProcess")
    public String writeFeedbackProcess(
            HttpSession session,
            @ModelAttribute BarrierfreeFeedbackDto params,
            @RequestParam("uploadFiles") List<MultipartFile> uploadFiles) {

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        params.setStudentId(studentDto.getId());

        System.out.println(">>> 컨트롤러 진입");
        System.out.println(">>> feedbackService is null? " + (feedbackService == null));

        try {
            // 파일 저장 및 다운로드 링크 생성 포함
            feedbackService.registerFeedbackWithAttachments(params, uploadFiles);

            System.out.println(">>> 서비스 호출 성공");

        } catch (Exception e) {

            System.out.println("서비스 호출 중 예외");

            e.printStackTrace();
        }

        return "redirect:/barrierFree/feedback";
    }

}

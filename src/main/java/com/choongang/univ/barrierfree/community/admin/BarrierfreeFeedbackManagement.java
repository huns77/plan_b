package com.choongang.univ.barrierfree.community.admin;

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

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackAnswer;
import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.service.BarrierfreeFeedbackServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeFeedbackManagement {

    @Autowired
    private BarrierfreeFeedbackServiceImpl feedbackService;

    @RequestMapping("feedbackManagement")
    public String feedback(Model model,
            HttpSession session,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord) {

        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            // 관리자 로그인 정보가 없다면 로그인 페이지로 리다이렉트
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

        int pageSize = 15;
        int offset = (page - 1) * pageSize;

        int totalCount = feedbackService.getFeedbackTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / (double) pageSize);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;

        List<Map<String, Object>> feedbackList = feedbackService.getFeedbackListPage(offset, pageSize,
                searchOption, searchWord);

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

        return "barrierfree/community/admin/feedbackManagement";
    }

    @RequestMapping("readFeedback")
    public String readFeedback(Model model,
            @RequestParam("id") int id,
            @RequestParam(value = "returnUrl", required = false) String returnUrl) {

        BarrierfreeFeedbackDto feedbackData = feedbackService.getFeedback(id);
        BarrierfreeFeedbackAnswer answerData = feedbackService.getAnswerByFeedbackId(id);
        StudentDto student = feedbackService.getStudentById(feedbackData.getStudentId());

        BarrierfreeFeedbackDto nextFeedback = feedbackService.getNextFeedback(id);
        BarrierfreeFeedbackDto prevFeedback = feedbackService.getPrevFeedback(id);

        model.addAttribute("feedbackData", feedbackData);
        model.addAttribute("answer", answerData);
        model.addAttribute("writerName", student != null ? student.getName() : "알 수 없음");
        model.addAttribute("nextFeedback", nextFeedback);
        model.addAttribute("prevFeedback", prevFeedback);

        // ✅ returnUrl이 없으면 일반 목록으로
        if (returnUrl == null || returnUrl.isBlank()) {
            returnUrl = "/admin/barrierFree/feedbackManagement";
        }
        model.addAttribute("returnUrl", returnUrl);

        return "barrierfree/community/admin/readFeedback";
    }

    @RequestMapping("writeAnswer")
    public String writeAnswer(HttpSession session,
            @RequestParam("feedbackId") int feedbackId,
            @RequestParam("content") String content) {

        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            // 관리자 로그인 정보가 없다면 로그인 페이지로 리다이렉트
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

        BarrierfreeFeedbackAnswer answerDto = new BarrierfreeFeedbackAnswer();
        answerDto.setFeedbackId(feedbackId);
        answerDto.setContent(content);
        answerDto.setAdminId(administrationDto.getId());

        feedbackService.registerAnswer(answerDto);

        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }   

    @RequestMapping("deleteAnswer")
    public String deleteAnswer(@RequestParam("id") int answerId, @RequestParam("feedbackId") int feedbackId) {
        feedbackService.deleteAnswer(answerId);
        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }

    @RequestMapping("updateAnswer")
    public String updateAnswer(
            @ModelAttribute BarrierfreeFeedbackAnswer answerDto,
            @RequestParam("feedbackId") int feedbackId) {
        feedbackService.updateAnswer(answerDto);
        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }

    @RequestMapping("studentFeedback")
    public String studentFeedback(Model model,
            HttpSession session,
            HttpServletRequest request, // ✅ 추가
            @RequestParam("id") int id,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord) {

        int pageSize = 15;
        int offset = (page - 1) * pageSize;

        int totalCount = feedbackService.getStudentFeedbackTotalCount(id, searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / (double) pageSize);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;

        List<Map<String, Object>> feedbackList = feedbackService.getStudentFeedbackListPage(id, offset, pageSize,
                searchOption, searchWord);

        String searchQuery = "";
        if (searchOption != null)
            searchQuery += "&searchOption=" + searchOption;
        if (searchWord != null)
            searchQuery += "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);

        // ✅ returnUrl 조립
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        String returnUrl = uri + (query != null ? "?" + query : "");

        // ✅ 모델에 추가
        model.addAttribute("returnUrl", returnUrl);

        model.addAttribute("studentFeedbackList", feedbackList);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("searchQuery", searchQuery);

        return "barrierfree/community/admin/studentFeedback";
    }

}

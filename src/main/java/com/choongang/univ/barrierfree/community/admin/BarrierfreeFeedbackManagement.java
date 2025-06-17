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
import com.choongang.univ.portal.dto.StudentDto;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeFeedbackManagement {

    @Autowired
    private BarrierfreeFeedbackServiceImpl feedbackService;

    @RequestMapping("feedbackManagement")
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
    public String readNotice(Model model,
            @RequestParam("id") int id) {

        BarrierfreeFeedbackDto feedbackData = feedbackService.getFeedback(id);
        BarrierfreeFeedbackAnswer answerData = feedbackService.getAnswerByFeedbackId(id);
        
        StudentDto student = feedbackService.getStudentById(feedbackData.getStudentId());

        model.addAttribute("feedbackData", feedbackData);
        model.addAttribute("answer", answerData); // null일 수도 있다
        model.addAttribute("writerName", student != null ? student.getName() : "알 수 없음");

        return "barrierfree/community/admin/readFeedback";
    }

    @RequestMapping("writeAnswer")
    public String writeAnswer(@RequestParam("feedbackId") int feedbackId,
            @RequestParam("content") String content) {
        BarrierfreeFeedbackAnswer answerDto = new BarrierfreeFeedbackAnswer();
        answerDto.setFeedbackId(feedbackId);
        answerDto.setContent(content);

        feedbackService.registerAnswer(answerDto);

        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }

    @RequestMapping("deleteAnswer")
    public String deleteAnswer(@RequestParam("id") int answerId, @RequestParam("feedbackId") int feedbackId) {
        feedbackService.deleteAnswer(answerId);
        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }

    @RequestMapping("updateAnswer")
    public String updateAnswer(@ModelAttribute BarrierfreeFeedbackAnswer answerDto,
            @RequestParam("feedbackId") int feedbackId) {
        feedbackService.updateAnswer(answerDto);
        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }

}

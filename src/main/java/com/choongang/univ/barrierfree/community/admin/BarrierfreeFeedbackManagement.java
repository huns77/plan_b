package com.choongang.univ.barrierfree.community.admin;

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
            @RequestParam(value = "categoryFilter", required = false, defaultValue = "all") String categoryFilter,
            @RequestParam(value = "answerFilter", required = false, defaultValue = "all") String answerFilter,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord) {


                
        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

        int pageSize = 15;
        int offset = (page - 1) * pageSize;

        // 필터링된 데이터 개수 및 마지막 페이지 계산
        int totalCount = feedbackService.getFilteredFeedbackTotalCount(categoryFilter, answerFilter, searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / (double) pageSize);

        // 페이지네이션: startPage, endPage 계산
        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage) endPage = lastPage;

    // 데이터 출력 전 확인
    System.out.println("categoryFilter: " + categoryFilter);
    System.out.println("answerFilter: " + answerFilter);
    System.out.println("searchOption: " + searchOption);
    System.out.println("searchWord: " + searchWord);

        // 필터링된 데이터 목록 가져오기
        List<Map<String, Object>> feedbackList = feedbackService.getFilteredFeedbackList(categoryFilter, answerFilter, searchOption, searchWord, offset, pageSize);

    // 리스트 출력
    System.out.println("Feedback List Size: " + feedbackList.size());
    if (feedbackList.isEmpty()) {
        System.out.println("Feedback list is empty.");
    } else {
        System.out.println("Feedback list data: " + feedbackList);
    }

        // 모델에 데이터 추가
        model.addAttribute("feedbackList", feedbackList);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);
        model.addAttribute("categoryFilter", categoryFilter);
        model.addAttribute("answerFilter", answerFilter);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);

        return "barrierfree/community/admin/feedbackManagement";
    }

    // 나머지 메서드들 (readFeedback, writeAnswer 등) 은 그대로 유지
    @RequestMapping("readFeedback")
    public String readNotice(Model model, @RequestParam("id") int id) {
        BarrierfreeFeedbackDto feedbackData = feedbackService.getFeedback(id);
        BarrierfreeFeedbackAnswer answerData = feedbackService.getAnswerByFeedbackId(id);
        StudentDto student = feedbackService.getStudentById(feedbackData.getStudentId());

        model.addAttribute("feedbackData", feedbackData);
        model.addAttribute("answer", answerData); // null일 수도 있다
        model.addAttribute("writerName", student != null ? student.getName() : "알 수 없음");

        return "barrierfree/community/admin/readFeedback";
    }

    @RequestMapping("writeAnswer")
    public String writeAnswer(HttpSession session,
            @RequestParam("feedbackId") int feedbackId,
            @RequestParam("content") String content) {

        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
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
    public String updateAnswer(@ModelAttribute BarrierfreeFeedbackAnswer answerDto,
            @RequestParam("feedbackId") int feedbackId) {
        feedbackService.updateAnswer(answerDto);
        return "redirect:/admin/barrierFree/readFeedback?id=" + feedbackId;
    }
}

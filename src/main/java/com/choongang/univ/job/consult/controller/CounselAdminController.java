package com.choongang.univ.job.consult.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult/admin")
public class CounselAdminController {

    @Autowired
    private AdminConsultService adminConsultService;

    @RequestMapping("consultList")
    public String consultList(Model model){
        List<AdminConsultListDto> consultList = adminConsultService.getAllconsultListForAdmin();
        model.addAttribute("consultList", consultList);
        System.out.println("consultList size : " + consultList.size());
        for (AdminConsultListDto dto : consultList) {
            System.out.println(dto);
        }
        return "job/consult/admin/consultList";
    }

    //상세내역 조회
    @RequestMapping("consultDetail")
    public String consultDetail(@RequestParam("id") int requestId, Model model){
        CounselRequestSaveDto dto = adminConsultService.findById(requestId);
        model.addAttribute("consult", dto);
        System.out.println(dto);
        return "job/consult/admin/consultDetail";
    }

    //승인
    @RequestMapping("approveConsult")
    public String approveConsult(@RequestParam("requestId") int requestId){
        adminConsultService.insertProcess(requestId, "승인", null);
        adminConsultService.updateState(requestId, "승인");
        return "redirect:/job/consult/admin/consultList";
    }

    //반려
    @RequestMapping(value = "rejectConsult", method = RequestMethod.POST)
    public String rejectConsult(@RequestParam("requestId") int requestId,
                                @RequestParam("newState") String newState,
                                @RequestParam("counselorComment") String comment){
        adminConsultService.insertProcess(requestId, newState, comment);
        adminConsultService.updateState(requestId, newState);

        return "redirect:/job/consult/admin/consultList";
    }

    //상담일지..
    @RequestMapping("consultLog")
    public String consultLog(Model model){
        List<Map<String, Object>> consultLogs = adminConsultService.getConsultLogs();
        model.addAttribute("consultLogs", consultLogs);
        return "job/consult/admin/consultLog";
    }

    @RequestMapping("logDetail")
    public String logDetail(@RequestParam("requestId") int requestId, Model model){
        List<Map<String, Object>> logDetailStudent = adminConsultService.getStudentLogsDetail(requestId);
        String feedback = adminConsultService.getStudentFeedback(requestId);
        model.addAttribute("studentLogs", logDetailStudent);
        model.addAttribute("studentFeedback", feedback != null ? feedback : "학생 피드백 없음");
        return "job/consult/admin/logDetail";
    }

    // @RequestMapping("feedbackDetail")
    // public String feedbackDetail(@RequestParam("requestId") int requestId, Model model){
    //     String feedback = adminConsultService.getStudentFeedback(requestId);
    //     model.addAttribute("studentFeedback", feedback != null ? feedback : "학생 피드백 없음");
    //     System.out.println("피드백 값 확인: " + feedback);
    //     return "job/consult/admin/logDetail";
    // }
}

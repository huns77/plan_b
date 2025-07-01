package com.choongang.univ.residence.main.controller;

import com.choongang.univ.kakao.pay.dto.KakaoPayApproveResponseDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyResponseDto;
import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationHistoryDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.service.ResidencePaymentServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceStudentService;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/residence/student")
public class ResidenceStudentController {

    @Autowired
    private ResidenceStudentService studentService;

    @Autowired
    private ResidencePaymentServiceImpl paymentService;

    @GetMapping("/applicationList")
    public String getApplicationPage(
            @ModelAttribute ResidencePaginationParamsDto params,
            Model model,
            HttpServletRequest request,
            HttpSession session
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (student == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=" + request.getRequestURI();
        }

        if (params.getPage() <= 0) {
            params.setPage(1);
        }
        if (params.getPageSize() <= 0) {
            params.setPageSize(1); // 기본값 설정
        }
        // 이 페이지에서는 pageSize를 1로 고정하여 한 번에 하나의 모집 일정만 보여주는 로직이 있으나,
        // 필요에 따라 이 부분을 유연하게 조절할 수 있습니다.
        params.setPageSize(1); // 예시: 한 번에 한 개의 모집 일정만 보여주도록 고정

        ResidencePageResponseDto<Map<String, Object>> pageResponse =
                studentService.getAllSchedulesWithRoomTypes(params, student.getId(), student.getGender());

        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("pageResponse", pageResponse);
        model.addAttribute("student", student);

        return "residence/student/applicationList";
    }

    @GetMapping("/apply/{roomRecruitId}")
    public String getApplicationForm(
            @PathVariable("roomRecruitId") Integer roomRecruitId,
            Model model,
            HttpServletRequest request,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage?redirectUrl=" + request.getRequestURI();
        }

        ResidenceApplicationScheduleRoomTypeDto roomDetail = studentService.getRoomRecruitDetail(roomRecruitId);

        if (roomDetail == null) {
            return "redirect:/residence/student/applicationList";
        }

        model.addAttribute("roomDetail", roomDetail);
        model.addAttribute("residenceApplicationFormDto", new ResidenceApplicationFormDto());
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/student/applicationForm";
    }

    @PostMapping("/apply/{roomRecruitId}")
    public String submitApplication(
            @PathVariable("roomRecruitId") Integer roomRecruitId,
            @ModelAttribute ResidenceApplicationFormDto formDto,
            HttpSession session,
            RedirectAttributes redirectAttributes,
            Model model,
            HttpServletRequest request
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage?redirectUrl=" + request.getRequestURI();
        }

        Integer studentId = student.getId();
        model.addAttribute("currentUri", request.getRequestURI());

        boolean success = studentService.submitApplication(roomRecruitId, studentId, formDto);

        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "기숙사 신청이 완료되었습니다.");
            return "redirect:/residence/student/applicationList";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "기숙사 신청에 실패했습니다. 유효하지 않은 모집 정보입니다.");
            return "redirect:/residence/student/apply/" + roomRecruitId;
        }
    }

    @GetMapping("/applicationHistory")
    public String getApplicationHistory(
            @ModelAttribute ResidencePaginationParamsDto params,
            Model model,
            HttpServletRequest request,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage?redirectUrl=" + request.getRequestURI();
        }

        if (params.getPage() <= 0) {
            params.setPage(1);
        }
        if (params.getPageSize() <= 0) {
            params.setPageSize(5);
        }

        ResidencePageResponseDto<ResidenceApplicationHistoryDto> pageResponse =
                studentService.getApplicationHistoryByStudentId(student.getId(), params);

        model.addAttribute("applicationHistory", pageResponse.getContent());
        model.addAttribute("pageResponse", pageResponse);
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("student", student);

        return "residence/student/applicationHistory";
    }

    @PostMapping("/cancelApplication/{applicationId}")
    public String cancelApplication(
            @PathVariable("applicationId") Integer applicationId,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage";
        }

        boolean success = studentService.cancelApplication(applicationId, student.getId());

        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "입사 취소 요청이 완료되었습니다.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "입사 취소 요청에 실패했습니다. 다시 시도해 주세요.");
        }

        return "redirect:/residence/student/applicationHistory";
    }

    @GetMapping("/payment/{applicationId}")
    public String getPayment(@PathVariable("applicationId") Integer applicationId) {
        KakaoPayReadyResponseDto response = paymentService.kakaoPayReadyProcess(applicationId);

        return "redirect:" + response.getNext_redirect_pc_url();
    }

    @GetMapping("/payment/approve")
    public String getPaymentApprove(
            @RequestParam("applicationId") Integer applicationId,
            @RequestParam("pg_token") String pgToken,
            RedirectAttributes redirectAttributes) {

        KakaoPayApproveResponseDto response = paymentService.kakaoPayApproveProcess(applicationId, pgToken);

        if (response != null) {
            redirectAttributes.addFlashAttribute("successMessage", "결제에 성공했습니다.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "결제에 실패했습니다.");
        }

        return "redirect:/residence/student/applicationHistory";
    }

    // 취소는 구현하지 않음
    @GetMapping("/payment/cancel")
    public String getPaymentCancel() {
        return "redirect:/residence/student/applicationHistory";
    }

    @GetMapping("/payment/fail")
    public String getPaymentFail() {
        return "redirect:/residence/student/applicationHistory";
    }
}
package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationHistoryDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.service.ResidenceStudentService;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/residence/student")
public class ResidenceStudentMainController {

    @Autowired
    private ResidenceStudentService residenceStudentService;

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
            params.setPageSize(1);
        }

        params.setPageSize(1);

        ResidencePageResponseDto<Map<String, Object>> pageResponse =
                residenceStudentService.getAllSchedulesWithRoomTypes(params, student.getId(), student.getGender());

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

        ResidenceApplicationScheduleRoomTypeDto roomDetail = residenceStudentService.getRoomRecruitDetail(roomRecruitId);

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

        boolean success = residenceStudentService.submitApplication(roomRecruitId, studentId, formDto);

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

        List<ResidenceApplicationHistoryDto> applicationHistory =
                residenceStudentService.getApplicationHistoryByStudentId(student.getId());

        model.addAttribute("applicationHistory", applicationHistory);
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("student", student);

        return "residence/student/applicationHistory";
    }

    /**
     * 학생의 기숙사 신청을 취소하는 요청을 처리합니다.
     *
     * @param applicationId      취소할 신청 ID
     * @param session            HTTP 세션
     * @param redirectAttributes 리다이렉트 속성
     * @return 리다이렉트 경로
     */
    @PostMapping("/cancelApplication/{applicationId}") // 새로운 엔드포인트
    public String cancelApplication(
            @PathVariable("applicationId") Integer applicationId,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage"; // 로그인 페이지로 리다이렉트
        }

        boolean success = residenceStudentService.cancelApplication(applicationId, student.getId());

        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "신청이 성공적으로 취소되었습니다.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "신청 취소에 실패했습니다. 이미 취소되었거나 납부 완료된 신청은 취소할 수 없습니다.");
        }

        return "redirect:/residence/student/applicationHistory"; // 신청 내역 페이지로 리다이렉트
    }
}
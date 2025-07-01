package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationHistoryDto; // 새로 추가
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

import java.util.List; // 추가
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

        params.setPageSize(1); // 이 부분은 페이지네이션 구현에 따라 조정 필요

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
            // 해당 roomRecruitId가 유효하지 않을 경우 에러 처리 또는 리다이렉트
            // 여기서는 임시로 메인 페이지로 리다이렉트 (실제 운영 시에는 404 페이지나 에러 메시지)
            return "redirect:/residence/student/applicationList";
        }

        model.addAttribute("roomDetail", roomDetail);
        model.addAttribute("residenceApplicationFormDto", new ResidenceApplicationFormDto()); // 신청 폼 데이터 바인딩을 위한 빈 객체
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/student/applicationForm"; // 신청 폼 View 경로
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
            return "redirect:/residence/student/applicationList"; // 신청 완료 후 신청 리스트 페이지로 리다이렉트 (예정된 페이지)
        } else {
            // 신청 실패 (예: 유효하지 않은 roomRecruitId)
            redirectAttributes.addFlashAttribute("errorMessage", "기숙사 신청에 실패했습니다. 유효하지 않은 모집 정보입니다.");
            return "redirect:/residence/student/apply/" + roomRecruitId; // 신청 폼으로 다시 리다이렉트
        }
    }

    /**
     * 학생의 기숙사 신청 내역을 조회하는 페이지를 반환합니다.
     *
     * @param model              모델
     * @param request            HTTP 요청
     * @param session            HTTP 세션
     * @param redirectAttributes 리다이렉트 속성
     * @return 뷰 이름
     */
    @GetMapping("/applicationHistory") // 새로운 엔드포인트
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

        return "residence/student/applicationHistory"; // 새로운 View 경로
    }
}
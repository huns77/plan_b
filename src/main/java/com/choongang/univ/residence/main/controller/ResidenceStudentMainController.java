package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.service.ResidenceStudentService;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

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
            HttpSession session // HttpSession 추가
    ) {
        if (params.getPage() <= 0) {
            params.setPage(1);
        }
        if (params.getPageSize() <= 0) {
            params.setPageSize(1);
        }

        params.setPageSize(1);

        // 세션에서 학생 정보 가져오기
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        Integer studentId = (student != null) ? student.getId() : null; // 학생 ID
        String studentGender = (student != null) ? student.getGender() : null; // 학생 성별 (StudentDto에 gender 필드가 있다고 가정)

        ResidencePageResponseDto<Map<String, Object>> pageResponse =
                residenceStudentService.getAllSchedulesWithRoomTypes(params, studentId, studentGender); // studentId, studentGender 전달

        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("pageResponse", pageResponse);
        model.addAttribute("student", student); // 로그인 여부 및 성별을 위해 student 객체도 전달

        return "residence/student/applicationList";
    }

    /**
     * 모집 방 상세 정보 및 신청 폼 페이지를 반환합니다.
     *
     * @param roomRecruitId 모집 방 ID
     * @param model         Model 객체
     * @return 뷰 경로
     */
    @GetMapping("/apply/{roomRecruitId}")
    public String getApplicationForm(
            @PathVariable("roomRecruitId") Integer roomRecruitId,
            Model model,
            HttpServletRequest request
    ) {
        // 1. roomRecruitId로 방 상세 정보 조회
        ResidenceApplicationScheduleRoomTypeDto roomDetail = residenceStudentService.getRoomRecruitDetail(roomRecruitId);

        if (roomDetail == null) {
            // 해당 roomRecruitId가 유효하지 않을 경우 에러 처리 또는 리다이렉트
            // 여기서는 임시로 메인 페이지로 리다이렉트 (실제 운영 시에는 404 페이지나 에러 메시지)
            return "redirect:/residence/student/main";
        }

        model.addAttribute("roomDetail", roomDetail);
        model.addAttribute("residenceApplicationFormDto", new ResidenceApplicationFormDto()); // 신청 폼 데이터 바인딩을 위한 빈 객체
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/student/applicationForm"; // 신청 폼 View 경로
    }

    /**
     * 학생의 기숙사 입사 신청을 처리합니다.
     *
     * @param roomRecruitId      신청할 모집 방 ID
     * @param formDto            신청 폼 데이터
     * @param session            HttpSession 객체 (학생 로그인 정보 가져오기 위함)
     * @param redirectAttributes 리다이렉트 시 메시지 전달용
     * @return 리다이렉트 경로
     */
    @PostMapping("/apply/{roomRecruitId}")
    public String submitApplication(
            @PathVariable("roomRecruitId") Integer roomRecruitId,
            @ModelAttribute ResidenceApplicationFormDto formDto,
            HttpSession session,
            RedirectAttributes redirectAttributes,
            Model model,
            HttpServletRequest request
    ) {
        // 1. 세션에서 학생 정보 가져오기
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            // 로그인 정보가 없으면 로그인 페이지로 리다이렉트
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다.");
            return "redirect:/portal/studentLoginPage?redirectUrl=" + request.getRequestURI();
        }

        Integer studentId = student.getId(); // StudentDto에서 학생 ID를 가져옴 (필요에 따라 필드명 변경)
        model.addAttribute("currentUri", request.getRequestURI());

        // 2. 서비스 계층으로 신청 처리 위임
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
}
package com.choongang.univ.job.reserve.controller;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.JobRoomFullDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveStdServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("job/reserve/student")
public class JobReserveStudentController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @Autowired
    private JobReserveStdServiceImpl jobReserveStdService;

    // 예약 신청 소개 페이지
    @RequestMapping("reserveIntro")
    public String reserveIntro(Model model) {
        model.addAttribute("currentMenu", "reserveIntro");
        return "job/reserve/student/reserveIntro";
    }

    // 예약 신청 홈
    @RequestMapping("reserveMainPage")
    public String reserveMainPage(Model model, HttpServletRequest request) {
        List<JobCollegeDto> collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);
        model.addAttribute("currentMenu", "reserveMainPage");

        return "job/reserve/student/reserveMainPage";
    }

    // 예약등록 페이지
    @RequestMapping("reservePage")
    public String reservePage(@RequestParam("roomId") int roomId, Model model, HttpSession session) {
        JobRoomDto jobRoomDto = jobReserveService.getRoomDtoService(roomId);
        JobRoomFullDto roomInfo = jobReserveAdminService.getRoomFullInfoService(roomId);
        model.addAttribute("jobRoomDto", jobRoomDto);
        model.addAttribute("roomInfo", roomInfo);
        model.addAttribute("currentMenu", "reserveMainPage");
        if (jobRoomDto == null) {
            // 1. 로그 남기기
            log.warn("❌ 존재하지 않는 roomId 요청: {}", roomId);

            // 2. 사용자에게 오류 페이지 or 안내 페이지로 리다이렉트
            return "redirect:/job/reserve/err/noRoomPage"; // 혹은 에러페이지로
        }

        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (dto == null) {
            // 🔒 로그인 안 된 상태 → 로그인 페이지로 이동 (리다이렉트)
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/reserve/student/reservePage?roomId=" + roomId;
        }
        String departName = jobReserveStdService.getDepartmentName(dto.getMajor());

        int buildingId = jobRoomDto.getBuildingId();
        JobBuildingDto jobBuildingDto = jobReserveService.getBuildingDtoService(buildingId);
        int collegeId = jobBuildingDto.getCollegeId();
        String collegeName = jobReserveService.getCollegeNameService(collegeId);
        List<String> imgList = jobReserveService.getImgLinkService(roomId);
        model.addAttribute("collegeName", collegeName);
        model.addAttribute("jobBuildingDto", jobBuildingDto);
        model.addAttribute("jobRoomDto", jobRoomDto);
        model.addAttribute("imgList", imgList);
        model.addAttribute("departName", departName);

        return "job/reserve/student/reservePage";
    }

    // @RequestMapping("paymentCompletePage")
    // public String paymentCompletePage(HttpSession session, Model model) {
    //     StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
    //     if (dto != null) {
    //         String date = (String) session.getAttribute("reserveDate");
    //         List<String> timeList = (List<String>) session.getAttribute("times");
    //         int roomId = (int) session.getAttribute("roomId");

    //         int studentId = dto.getId();
    //         LocalDate reserveDate = LocalDate.parse(date);

    //         JobReservationViewDto reservationInfoList =
    //             jobReserveStdService.getReservationInfo(studentId, roomId, reserveDate);

    //         model.addAttribute("currentMenu", "reserveMainPage");
    //         model.addAttribute("reservationInfoList", reservationInfoList);
    //         model.addAttribute("date", date);
    //         model.addAttribute("timeList", timeList);

    //         session.removeAttribute("reserveDate");
    //         session.removeAttribute("times");
    //         session.removeAttribute("roomId");
    //         session.removeAttribute("tid");

    //         session.removeAttribute("tid");
    //         session.removeAttribute("selectionId");
    //         session.removeAttribute("reserveDate");
    //         session.removeAttribute("roomId");
    //         session.removeAttribute("qty");
    //         session.removeAttribute("times");
    //         session.removeAttribute("totalAmount");
    //         session.removeAttribute("facilityFee");
    //         session.removeAttribute("productCount");            

    //         return "job/reserve/student/paymentCompletePage";
    //     }

    //     return "redirect:/portal/studentLoginPage";
    // }
@RequestMapping("paymentCompletePage")
public String paymentCompletePage(HttpSession session, Model model) {
    StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
    if (dto != null) {
        String date = (String) session.getAttribute("reserveDate");
        List<String> timeList = (List<String>) session.getAttribute("times");
        Integer roomId = (Integer) session.getAttribute("roomId");
        Integer qty = (Integer) session.getAttribute("qty");
        Integer selectionId = (Integer) session.getAttribute("selectionId");
        Integer totalAmount = (Integer) session.getAttribute("totalAmount");
        Integer facilityFee = (Integer) session.getAttribute("facilityFee");
        Integer productCount = (Integer) session.getAttribute("productCount");

        int studentId = dto.getId();
        LocalDate reserveDate = LocalDate.parse(date);

        JobReservationViewDto reservationInfoList =
            jobReserveStdService.getReservationInfo(studentId, roomId, reserveDate);

        // 📌 모델에 모두 담기
        model.addAttribute("currentMenu", "reserveMainPage");
        model.addAttribute("reservationInfoList", reservationInfoList);
        model.addAttribute("date", date);
        model.addAttribute("timeList", timeList);
        model.addAttribute("roomId", roomId);
        model.addAttribute("qty", qty);
        model.addAttribute("selectionId", selectionId);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("facilityFee", facilityFee);
        model.addAttribute("productCount", productCount);

        // 📌 세션 정리 (중복 제거)
        List<String> keysToRemove = List.of(
            "reserveDate", "times", "roomId", "qty",
            "selectionId", "totalAmount", "facilityFee", "productCount", "tid"
        );
        keysToRemove.forEach(session::removeAttribute);

        return "job/reserve/student/paymentCompletePage";
    }

    return "redirect:/portal/studentLoginPage";
}


    @RequestMapping("myPage")
    public String myPage(HttpSession session, Model model) {
        model.addAttribute("currentMenu", "myPage");

        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (dto != null) {
            return "job/reserve/student/myPage";
        }
        return "redirect:/portal/studentLoginPage?redirectUrl=/job/reserve/student/myPage";
    }

    // 예약 등록 페이지 - test용도
    @RequestMapping("bookingPage")
    public String booking() {
        return "job/reserve/student/bookingPage";
    }

    @RequestMapping("reserveSurvey")
    public String reserveSurvey() {
        return "job/reserve/student/reserveSurvey";
    }

}

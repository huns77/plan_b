package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.job.reserve.service.KaKaoPayService;
import com.choongang.univ.portal.dto.StudentDto;
import lombok.extern.slf4j.Slf4j;
import jakarta.servlet.http.HttpSession;

@Slf4j
@Controller
@RequestMapping("job/pay")
public class JobKaKaoPayViewController {

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @Autowired
    private KaKaoPayService kaKaoPayService;

    // 카카오페이 결제 성공 후 호출
    @GetMapping("success")
    public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
        System.out.println("🎯 kakaoPaySuccess 진입"); // 🔥 이거 먼저 넣어봐
        try {
            System.out.println("🎯try  kakaoPaySuccess 진입"); // 🔥 이거 먼저 넣어봐
            String tid = (String) session.getAttribute("tid");
            if (tid == null) {
                System.out.println("❌ TID가 세션에 없음.");
                return "redirect:/job/reserve/payFail";
            }

            kaKaoPayService.kakaoPayApprove(tid, pgToken, session); // 승인 처리

            Integer selectionId = (Integer) session.getAttribute("selectionId");
            if (selectionId != null) {
                int updated = jobReserveService.updateStatusToSuccess(selectionId); // ✅ 상태 업데이트
                if (updated > 0) {
                    System.out.println("✅ 상태 업데이트 완료 (S)");
                } else {
                    System.out.println("⚠️ 상태 업데이트 실패: 해당 tid 없음");
                }
            }
            System.out.println("selectionId는" + selectionId + "입니다");
            saveReservationFromSession(session); // 예약 정보 등록

            return "redirect:/job/reserve/student/paymentCompletePage"; // 성공 페이지
        } catch (Exception e) {
            log.error("결제 승인 또는 예약 처리 실패", e);
            return "redirect:/job/reserve/payFail?error=server_error";
        }
    }

    

    private void saveReservationFromSession(HttpSession session) {
        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (dto == null) {
            log.error("❌ 세션에 studentLoginInfo가 없음. 로그인 세션이 만료되었거나 저장되지 않았음.");
            return;
        }
        String dateStr = (String) session.getAttribute("reserveDate");
        int roomId = (int) session.getAttribute("roomId");
        int qty = (int) session.getAttribute("qty");
        List<String> times = (List<String>) session.getAttribute("times");
        String tid = (String) session.getAttribute("tid");
        // StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        int studentId = dto.getId();

        System.out.println("🔍 saveReservationFromSession() 진입");
        System.out.println("📦 reserveDate = " + dateStr);
        System.out.println("📦 roomId = " + roomId);
        System.out.println("📦 qty = " + qty);
        System.out.println("📦 times = " + times);
        System.out.println("📦 student = " + (dto != null ? dto.getId() : "null"));

        List<JobLectureReserveDto> reservationList = new ArrayList<>();
        for (String timeStr : times) {
            JobLectureReserveDto dtoObj = new JobLectureReserveDto();
            dtoObj.setRoomId(roomId);
            dtoObj.setStudentId(studentId);
            dtoObj.setReserveDate(LocalDate.parse(dateStr));
            dtoObj.setReserveTime(LocalTime.parse(timeStr));
            dtoObj.setIsCancel("N");
            dtoObj.setTid(tid);
            dtoObj.setHumanCount(qty);
            reservationList.add(dtoObj);
        }

        jobReserveService.insertBatch(reservationList);
    }

}

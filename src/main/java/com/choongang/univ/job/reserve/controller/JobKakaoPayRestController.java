package com.choongang.univ.job.reserve.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.job.reserve.service.KaKaoPayService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

// JSON 반환용 (결제 준비 API)
@Slf4j
@RestController
@RequestMapping("api/job/pay")
public class JobKakaoPayRestController {

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @Autowired
    private KaKaoPayService kaKaoPayService;

    // 카카오페이 띄우기
    @PostMapping("float")
    public ResponseEntity<?> payDeposit(HttpSession session, @RequestBody Map<String, Object> request) {
        try {
            // 예약 정보 세션 저장
            session.setAttribute("reserveDate", request.get("date"));
            session.setAttribute("roomId", Integer.parseInt(request.get("roomId").toString()));
            session.setAttribute("qty", Integer.parseInt(request.get("qty").toString()));
            session.setAttribute("times", request.get("times")); // List<String> 들어옴

            Map<String, Object> response = kaKaoPayService.popKakao();
            session.setAttribute("tid", response.get("tid")); // 결제 승인용 TID 저장
            return ResponseEntity.ok(response);
        } catch (HttpClientErrorException e) {
            return ResponseEntity
                    .status(e.getStatusCode())
                    .body(Map.of("error", "카카오페이 준비 요청 실패", "message", e.getResponseBodyAsString()));
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(Map.of("error", "서버 오류", "message", e.getMessage()));
        }

    }

    // 카카오페이 결제 승인

    // 카카오페이 결제 성공 후 호출
    @GetMapping("success")
    public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
        try {
            String tid = (String) session.getAttribute("tid");
            if (tid == null) {
                return "redirect:/job/reserve/payFail";
            }

            kaKaoPayService.kakaoPayApprove(tid, pgToken); // 승인 처리

            saveReservationFromSession(session); // 예약 정보 등록

            return "redirect:/job/reserve/paySuccess"; // 성공 페이지
        } catch (Exception e) {
            log.error("결제 승인 또는 예약 처리 실패", e);
            return "redirect:/job/reserve/payFail?error=server_error";
    }
    }

    private void saveReservationFromSession(HttpSession session) {
        String dateStr = (String) session.getAttribute("reserveDate");
        int roomId = (int) session.getAttribute("roomId");
        int qty = (int) session.getAttribute("qty");
        List<String> times = (List<String>) session.getAttribute("times");

        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        int studentId = dto.getId();

        List<JobLectureReserveDto> reservationList = new ArrayList<>();
        for (String timeStr : times) {
            JobLectureReserveDto dtoObj = new JobLectureReserveDto();
            dtoObj.setRoomId(roomId);
            dtoObj.setStudentId(studentId);
            dtoObj.setReserveDate(LocalDate.parse(dateStr));
            dtoObj.setReserveTime(LocalTime.parse(timeStr));
            dtoObj.setIsCancel("N");
            dtoObj.setHumanCount(qty);
            reservationList.add(dtoObj);
        }

        jobReserveService.insertBatch(reservationList);
    }

}    // @GetMapping("pay/success")
    // public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken,
    // HttpSession session) {
    // String tid = (String) session.getAttribute("tid");
    // if (tid == null) {
    // // TID가 없는 경우 (예외 상황), 실패 페이지로 리다이렉트
    // System.out.println("❌ TID 누락: 결제 준비가 선행되지 않았습니다.");
    // return "redirect:/job/reserve/payFail"; // 실패 페이지 URL (예시)
    // }

    // try {
    // // 1. 결제 승인 처리 (서비스 계층 호출)
    // kaKaoPayService.kakaoPayApprove(tid, pgToken); // 이 메서드는 Map을 반환하지 않아도 됨

    // // 2. 학생 & 기기 정보
    // BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto)
    // session.getAttribute("bfRegisterDisabilityStudentDto");
    // Integer equipmentId = (Integer) session.getAttribute("selectedEquipmentId");

    // System.out.println("✅ kakaoPaySuccess 진입"); //
    // System.out.println("📦 TID: " + tid);
    // System.out.println("📦 Student: " + (studentDto != null ? studentDto.getId()
    // : "null"));

    // if (studentDto == null || equipmentId == null) {
    // System.out.println("❌ 세션 정보 없음: student=" + studentDto + ", equipmentId=" +
    // equipmentId);
    // return "redirect:/job/reserve/payFail?error=info_missing"; // 정보 누락 시 실패 페이지로
    // 리다이렉트
    // }

    // int studentId = studentDto.getId();

    // // 3. 대여 신청 처리
    // System.out.println("🤖 대여신청 시도: equipmentId=" + equipmentId + ", studentId="
    // + studentId);
    // barrierfreeRentalService.insertRentalRecord(equipmentId, studentId);

    // // 4. 모든 처리가 성공했으니, 사용자 브라우저를 최종 성공 화면으로 리다이렉트
    // System.out.println("✅ 결제 및 대여 신청 완료. 성공 페이지로 리다이렉트합니다.");
    // return "redirect:/barrierFree/paySuccess"; // <<<<<< 이 경로가 실제 성공 화면을 보여주는 URL

    // } catch (Exception e) {
    // System.err.println("❌ 서버 오류 발생 (kakaoPaySuccess): " + e.getMessage());
    // e.printStackTrace(); // 자세한 오류 스택 트레이스 출력
    // return "redirect:/barrierFree/payFail?error=server_error"; // 오류 발생 시 실패 페이지로
    // 리다이렉트
    // }
    // }
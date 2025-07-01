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
import com.choongang.univ.job.reserve.dto.JobKakaoPayRequestDto;
import com.choongang.univ.job.reserve.dto.JobPaySelectDto;
import com.choongang.univ.job.reserve.service.JobKakaoPayService;
import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.rental.service.residenceRentalService;

import jakarta.servlet.http.HttpSession;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// JSON 반환용 (결제 준비 API)
@RestController
@Slf4j
@RequestMapping("/api/job/pay")
public class JobKakaoPayRestController {

    @Autowired
    private JobKakaoPayService jobKakaoPayService;

    // @PostMapping("reservation")
    // public ResponseEntity<?> payDeposit(@RequestBody Map<String, Object> payload, HttpSession session) {
    //     try {
    //         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
    //         int studentId = studentDto.getId();

    //         int roomId = Integer.parseInt(payload.get("roomId").toString());
    //         int totalAmount = Integer.parseInt(payload.get("totalAmount").toString());
    //         String reserveDate = (String) payload.get("reserveDate");
    //         List<String> reserveTimes = (List<String>) payload.get("reserveTimes");
    //         // int totalAmount = Integer.parseInt(payload.get("totalAmount").toString());

    //         String reserveTimesStr = String.join(",", reserveTimes);

    //         int selectionId = jobKakaoPayService.insertReservation(
    //                 studentId, roomId, reserveDate, reserveTimesStr, totalAmount);

    //         JobPaySelectDto dto = jobKakaoPayService.getReservationById(selectionId);
    //         Map<String, Object> kakaoResponse = jobKakaoPayService.popKakao(dto);

    //         session.setAttribute("tid", kakaoResponse.get("tid"));
    //         session.setAttribute("selectionId", selectionId);

    //         return ResponseEntity.ok(kakaoResponse);
    //     } catch (Exception e) {
            
    //         return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
    //     }
    // }

//    @PostMapping("reservation")
// public ResponseEntity<?> payDeposit(@RequestBody Map<String, Object> payload, HttpSession session) {
//     try {
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         if (studentDto == null) {
//             log.error("세션에 studentLoginInfo가 없습니다.");
//             return ResponseEntity.badRequest().body(Map.of("error", "로그인 정보 누락"));
//         }
//         int studentId = studentDto.getId();

//         Object roomIdObj = payload.get("roomId");
//         Object totalAmountObj = payload.get("totalAmount");

//         if (roomIdObj == null || totalAmountObj == null) {
//             log.warn("roomId 또는 totalAmount 누락: {}", payload);
//             return ResponseEntity.badRequest().body(Map.of("error", "roomId 또는 totalAmount가 누락되었습니다."));
//         }

//         int roomId = Integer.parseInt(roomIdObj.toString());
//         int totalAmount = Integer.parseInt(totalAmountObj.toString());

//         String reserveDate = (String) payload.get("reserveDate");
//         List<String> reserveTimes = (List<String>) payload.get("reserveTimes");
//         String reserveTimesStr = String.join(",", reserveTimes);

//         log.info("📌 예약 요청 정보: studentId={}, roomId={}, reserveDate={}, reserveTimes={}, totalAmount={}",
//                  studentId, roomId, reserveDate, reserveTimesStr, totalAmount);

//         int selectionId = jobKakaoPayService.insertReservation(
//             studentId, roomId, reserveDate, reserveTimesStr, totalAmount);

//         JobPaySelectDto dto = jobKakaoPayService.getReservationById(selectionId);
//         if (dto == null) {
//             log.error("선택 ID로 예약 정보 조회 실패: {}", selectionId);
//             throw new IllegalStateException("예약 정보가 존재하지 않습니다.");
//         }

//         Map<String, Object> kakaoResponse = jobKakaoPayService.popKakao(dto);
//         session.setAttribute("tid", kakaoResponse.get("tid"));
//         session.setAttribute("selectionId", selectionId);

//         return ResponseEntity.ok(kakaoResponse);

//     } catch (Exception e) {
//         log.error("❌ 예약 처리 중 오류 발생", e);
//         return ResponseEntity.internalServerError().body(
//             Map.of("error", e.getClass().getName(), "message", e.getMessage()));
//     }
// } 
// @PostMapping("reservation")
// public ResponseEntity<?> payDeposit(@RequestBody Map<String, Object> payload, HttpSession session) {
//     int roomId = 0;
// Object roomIdObj = payload.get("roomId");

// if (roomIdObj == null) {
//     log.error("roomId가 null입니다. payload: {}", payload);  // 로그 찍기
//     throw new IllegalArgumentException("roomId가 전달되지 않았습니다.");
// }
//     try {
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         int studentId = studentDto.getId();

//          roomId = Integer.parseInt(payload.get("roomId").toString());
//         int totalAmount = Integer.parseInt(payload.get("totalAmount").toString());
//         String reserveDate = (String) payload.get("reserveDate");
//         List<String> reserveTimes = (List<String>) payload.get("reserveTimes");
//         String reserveTimesStr = String.join(",", reserveTimes);

//         System.out.println("📌 입력값 확인:");
//         System.out.println("studentId = " + studentId);
//         System.out.println("roomId = " + roomId);
//         System.out.println("reserveDate = " + reserveDate);
//         System.out.println("reserveTimes = " + reserveTimesStr);
//         System.out.println("totalAmount = " + totalAmount);

//         int selectionId = jobKakaoPayService.insertReservation(
//             studentId, roomId, reserveDate, reserveTimesStr, totalAmount);

//         System.out.println("✅ selectionId = " + selectionId);

//         JobPaySelectDto dto = jobKakaoPayService.getReservationById(selectionId);
//         System.out.println("✅ dto from DB = " + dto);

//         Map<String, Object> kakaoResponse = jobKakaoPayService.popKakao(dto);

//         session.setAttribute("tid", kakaoResponse.get("tid"));
//         session.setAttribute("selectionId", selectionId);

//         return ResponseEntity.ok(kakaoResponse);

//     } catch (Exception e) {
//         // 콘솔 전체 로그 출력
//         e.printStackTrace();

//         // 응답에 메시지로 전달
//         return ResponseEntity.internalServerError().body(
//             Map.of(
//                 "error", e.getClass().getName(),
//                 "message", e.getMessage()
//             )
//         );
//     }
// }

    @Autowired
    private residenceRentalService rentalService;

    // 카카오페이 띄우기
    @PostMapping("/payDeposit")
    public ResponseEntity<?> payDeposit(HttpSession session) {
        try {
            Map<String, Object> response = rentalService.popKakao();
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
    @GetMapping("/success")
    public ResponseEntity<?> kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
        String tid = (String) session.getAttribute("tid");
        if (tid == null) {
            return ResponseEntity
                .badRequest()
                .body(Map.of("error", "TID 누락", "message", "결제 준비가 선행되지 않았습니다."));
        }

        try {
            Map<String, Object> response = rentalService.kakaoPayApprove(tid, pgToken);
            return ResponseEntity.ok(response);
        } catch (HttpClientErrorException e) {
            return ResponseEntity
                .status(e.getStatusCode())
                .body(Map.of("error", "카카오페이 승인 요청 실패", "message", e.getResponseBodyAsString()));
        } catch (Exception e) {
            return ResponseEntity
                .internalServerError()
                .body(Map.of("error", "서버 오류", "message", e.getMessage()));
        }
    }
    // @GetMapping("success")
    // public ResponseEntity<?> kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
    //     String tid = (String) session.getAttribute("tid");
    //     Integer selectionId = (Integer) session.getAttribute("selectionId");

    //     if (tid == null || selectionId == null) {
    //         return ResponseEntity
    //                 .badRequest()
    //                 .body(Map.of("error", "세션 정보 누락", "message", "결제 준비가 선행되지 않았습니다."));
    //     }

    //     try {
    //         // ✅ 예약 정보 조회
    //         JobPaySelectDto dto = jobKakaoPayService.getReservationById(selectionId);

    //         // ✅ 결제 승인 요청 (tid, pg_token, 예약 정보)
    //         Map<String, Object> response = jobKakaoPayService.kakaoPayApprove(tid, pgToken, dto);

    //         // ✅ 예약 상태 업데이트 (선택)
    //         jobKakaoPayService.updateStatus(selectionId, "SUCCESS");

    //         return ResponseEntity.ok(response);
    //     } catch (Exception e) {
    //         return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
    //     }
    // }
}
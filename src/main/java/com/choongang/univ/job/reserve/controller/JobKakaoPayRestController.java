package com.choongang.univ.job.reserve.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.choongang.univ.job.reserve.dto.JobPaySelectDto;
import com.choongang.univ.job.reserve.dto.RefundRequestDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.job.reserve.service.KaKaoPayService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

// JSON 반환용 (결제 준비 API)
@Slf4j
@RestController
@RequestMapping("api/job/pay")
public class JobKakaoPayRestController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @Autowired
    private KaKaoPayService kaKaoPayService;

    // 카카오페이 띄우기
    @PostMapping("float")
    public ResponseEntity<?> payDeposit(HttpSession session, @RequestBody Map<String, Object> request) {
        try {
            // 1. 예약 정보 세션 저장
            session.setAttribute("reserveDate", request.get("date"));
            session.setAttribute("roomId", Integer.parseInt(request.get("roomId").toString()));
            session.setAttribute("qty", Integer.parseInt(request.get("qty").toString()));
            session.setAttribute("times", request.get("times")); // List<String> 들어옴

            // 2. 카카오페이 요청
            Map<String, Object> response = kaKaoPayService.popKakao(session);
            String tid = (String) response.get("tid");
            session.setAttribute("tid", tid); // 세션 저장
            // session.setAttribute("tid", response.get("tid")); // 결제 승인용 TID 저장

            // 3. selectionId로 DB에 TID 업데이트
            Integer selectionId = (Integer) session.getAttribute("selectionId");
            if (selectionId != null && tid != null) {
                jobReserveService.updateTidById(selectionId, tid);
            } else {
                log.warn("⚠️ selectionId 또는 tid 누락: selectionId={}, tid={}", selectionId, tid);
            }

            // 4. 리턴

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

    // 결제 선택 사항 저장
    @PostMapping("submit-reserve-intent")
    public ResponseEntity<?> saveReserveIntent(@RequestBody Map<String, Object> payload, HttpSession session) {
        try {
            StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

            String dateStr = payload.get("date").toString();
            int roomId = Integer.parseInt(payload.get("roomId").toString());
            int qty = Integer.parseInt(payload.get("qty").toString());
            List<String> times = (List<String>) payload.get("times");

            int facilityFee = jobReserveService.getFacilityFee(roomId); // 강의실별 요금 조회
            int totalAmount = facilityFee * times.size(); // 총액 계산
            int productCount = times.size();
            JobPaySelectDto dto = new JobPaySelectDto();
            dto.setStudentId(student.getId());
            dto.setRoomId(roomId);
            dto.setQty(qty);
            dto.setReserveDate(LocalDate.parse(dateStr));
            dto.setReserveTimes(String.join(",", times));
            dto.setFacilityFee(facilityFee); // 예시
            dto.setTotalAmount(totalAmount); // 예시
            dto.setStatus("W");
            dto.setCreatedAt(LocalDateTime.now());

            // DB 저장
            int id = jobReserveService.savePreReservation(dto);
            session.setAttribute("selectionId", id);
            session.setAttribute("totalAmount", totalAmount); // 카카오페이용
            session.setAttribute("facilityFee", facilityFee); // 필요 시 사용
            session.setAttribute("productCount", productCount); // 상품수 (시간)
            return ResponseEntity.ok(Map.of("result", "ok"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // 환불
    @PostMapping("refund")
    public ResponseEntity<?> refund(@RequestBody RefundRequestDto request) {
        try {
            log.info("🔁 카카오 환불 요청 시작: {}", request);

            Map<String, Object> statusResult = kaKaoPayService.checkPaymentStatus(request.getTid());
            if (statusResult.containsKey("error")) {
                return ResponseEntity.status(500).body(Map.of("error", "결제 상태 조회 실패"));
            }

            Map<String, Object> cancelAvailable = (Map<String, Object>) statusResult.get("cancel_available_amount");
            int cancelableAmount = ((Number) cancelAvailable.get("total")).intValue();

            if (cancelableAmount < request.getCancelAmount()) {
                return ResponseEntity.status(400).body(Map.of("error", "환불 가능 금액 부족"));
            }

            Map<String, Object> result = kaKaoPayService.refund(request.getTid(), request.getCancelAmount());
            if (result.containsKey("error")) {
                return ResponseEntity.status(500).body(Map.of("error", "환불 실패"));
            }

            String canceledAt = (String) result.get("canceled_at");
            Map<String, Object> canceledAmountInfo = (Map<String, Object>) result.get("canceled_amount");
            int canceledAmount = ((Number) canceledAmountInfo.get("total")).intValue();

            jobReserveAdminService.markAsRefunded(request.getReserveId());

            return ResponseEntity.ok(Map.of(
                    "result", "ok",
                    "canceledAt", canceledAt,
                    "canceledAmount", canceledAmount));
        } catch (Exception e) {
            log.error("❌ 카카오페이 환불 실패", e);
            return ResponseEntity.status(500).body(Map.of("error", "exception"));
        }
    }

    // @PostMapping("refund")
    // public ResponseEntity<?> refund(@RequestBody RefundRequestDto request) {
    // try {
    // log.info("🔁 카카오 환불 요청 시작: {}", request);
    // // ✅ 1. 결제 상태 사전 조회 (추가된 부분)
    // Map<String, Object> statusResult =
    // kaKaoPayService.checkPaymentStatus(request.getTid());
    // if (statusResult.containsKey("error")) {
    // return ResponseEntity.status(500).body(Map.of("error", "결제 상태 조회 실패"));
    // }

    // Map<String, Object> amountInfo = (Map<String, Object>)
    // statusResult.get("amount");
    // Integer cancelableAmount = (Integer)
    // amountInfo.get("cancel_available_amount");
    // if (cancelableAmount == null || cancelableAmount < request.getCancelAmount())
    // {
    // return ResponseEntity.status(400).body(Map.of("error", "환불 가능 금액 부족"));
    // }

    // Map<String, Object> result = kaKaoPayService.refund(request.getTid(),
    // request.getCancelAmount());

    // if (result.containsKey("error")) {
    // return ResponseEntity.status(500).body(Map.of("error", "환불 실패"));
    // }

    // // ✅ 예: DB에 반영하거나, 프론트에 보여줄 데이터 구성
    // String canceledAt = (String) result.get("canceled_at");
    // Integer canceledAmount = ((Map<String, Integer>)
    // result.get("amount")).get("cancelled");

    // jobReserveAdminService.markAsRefunded(request.getReserveId());

    // return ResponseEntity.ok(Map.of(
    // "result", "ok",
    // "canceledAt", canceledAt,
    // "canceledAmount", canceledAmount));
    // } catch (Exception e) {
    // log.error("❌ 카카오페이 환불 실패", e);
    // return ResponseEntity.status(500).body(Map.of("error", "exception"));
    // }
    // }

}
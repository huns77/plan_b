package com.choongang.univ.residence.rental.controller;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import com.choongang.univ.residence.rental.service.ResidenceRentalPayService;
import com.choongang.univ.residence.rental.service.residenceRentalService;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/residence/rental")
public class residenceRentalPayController {
    @Autowired
    private ResidenceRentalPayService payService;

    // 카카오페이 띄우기
    // 카카오페이 결제 준비
    @PostMapping("/ChargePointsViaKakaoPay")
    public ResponseEntity<?> kakaoPayReady(HttpSession session) {
        try {
            Map<String, Object> response = payService.kakaoPayReady();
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
            Map<String, Object> response = payService.kakaoPayApprove(tid, pgToken);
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
}

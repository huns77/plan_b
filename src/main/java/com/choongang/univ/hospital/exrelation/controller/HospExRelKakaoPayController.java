package com.choongang.univ.hospital.exrelation.controller;


import com.choongang.univ.hospital.dto.HospKakaoPayRequestDto;
import com.choongang.univ.hospital.dto.KakaoApproveResponse;
import com.choongang.univ.hospital.dto.KakaoReadyResponse;
import com.choongang.univ.hospital.exrelation.service.HospExRelKakaoPayService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.net.URI;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("hosp/exrelation")
@RequiredArgsConstructor
public class HospExRelKakaoPayController {

    private final HospExRelKakaoPayService kakaoPayService;

    @PostMapping("/kakaoPay")
    public ResponseEntity<Map<String, String>> kakaoPayReady(
            @RequestBody HospKakaoPayRequestDto req,
            HttpSession session) {

        // 1) 카카오에 payment/ready 요청
        KakaoReadyResponse resp = kakaoPayService.kakaoPayReady(req.getReceiptId(), req.getAmount());

        // 2) TID를 세션이나 캐시에 저장 (DB 스키마 변경 없이)
        //    → 세션에 저장할 때는 key 충돌 주의: receiptId별로 구분
        session.setAttribute("KAKAO_TID_" + req.getReceiptId(), resp.getTid());

        // 3) 우리 DB에는 receiptId, method만 기록
//        mapper.insertPayment(req.getReceiptId(), "KAKAO");

        // 4) 클라이언트에 next_redirect_pc_url 리턴
        return ResponseEntity.ok(Map.of("url", resp.getNext_redirect_pc_url()));
    }


    @GetMapping("/kakaoPayApprove")
    public void kakaoPayApprove(
            @RequestParam int receiptId,
            @RequestParam("pg_token") String pgToken,
            HttpSession session,
            HttpServletResponse response
    ) throws IOException {

        // 1) 세션에서 TID 꺼내기
        String tid = (String) session.getAttribute("KAKAO_TID_" + receiptId);
        if (tid == null) {
            throw new IllegalStateException("세션에 저장된 TID가 없습니다. receiptId=" + receiptId);
        }

        // 2) 결제 승인 처리
        kakaoPayService.kakaoPayApprove(receiptId, tid, pgToken);

        // 3) 승인 후 원래 페이지로 Redirect
        String returnUrl = (String) session.getAttribute("RETURN_URL");
        if (returnUrl == null) returnUrl = "/exRelation/hospital";
        response.sendRedirect(returnUrl);
    }
}

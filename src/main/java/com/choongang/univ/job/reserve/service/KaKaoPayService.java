package com.choongang.univ.job.reserve.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class KaKaoPayService {

    @Value("${job.kakao.api.secret-key}")
    private String secretKey;

    @Value("${job.kakao.api.cid}")
    private String cid;

    @Value("${job.kakao.api.approval-url}")
    private String approvalUrl;

    @Value("${job.kakao.api.cancel-url}")
    private String cancelUrl;

    @Value("${job.kakao.api.fail-url}")
    private String failUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    // 카카오 페이
    public Map<String, Object> popKakao(HttpSession session) {

        // 1. Header
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Integer totalAmount = (Integer) session.getAttribute("totalAmount");
        Integer productCount = (Integer) session.getAttribute("productCount");
        Integer selectionId = (Integer) session.getAttribute("selectionId");
        // Integer facilityFee = (Integer) session.getAttribute("facilityFee");
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (totalAmount == null || productCount == null || selectionId == null || student == null) {
            throw new IllegalStateException("필수 세션 값 누락");
        }

        String partnerOrderId = "reserve_" + selectionId;
        String partnerUserId = "student_" + student.getId();
        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("partner_order_id", partnerOrderId);
        body.put("partner_user_id", partnerUserId);
        body.put("item_name", "강의실 예약 결제");
        body.put("quantity", productCount);
        body.put("total_amount", totalAmount);
        body.put("vat_amount", 0);
        body.put("tax_free_amount", 0);
        body.put("approval_url", approvalUrl);
        body.put("cancel_url", cancelUrl);
        body.put("fail_url", failUrl);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        String url = "https://open-api.kakaopay.com/online/v1/payment/ready";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    // 결제 승인
    public Map<String, Object> kakaoPayApprove(String tid, String pgToken, HttpSession session) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Integer selectionId = (Integer) session.getAttribute("selectionId");
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (selectionId == null || student == null) {
            throw new IllegalStateException("승인 처리에 필요한 세션 값 누락");
        }

        String partnerOrderId = "reserve_" + selectionId;
        String partnerUserId = "student_" + student.getId();

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("tid", tid);
        body.put("partner_order_id", partnerOrderId);
        body.put("partner_user_id", partnerUserId);
        body.put("pg_token", pgToken);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        String url = "https://open-api.kakaopay.com/online/v1/payment/approve";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    private HttpHeaders getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.set("Content-type", "application/json");

        return headers;
    }

    public Map<String, Object> refund(String tid, int cancelAmount) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "SECRET_KEY " + secretKey);
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("cid", cid);
            body.add("tid", tid);
            body.add("cancel_amount", String.valueOf(cancelAmount));
            body.add("cancel_tax_free_amount", "0");

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    "https://open-api.kakaopay.com/online/v1/payment/cancel",
                    request,
                    Map.class);

            Map<String, Object> responseBody = response.getBody();
            log.info("카카오 환불 응답: {}", responseBody); // ✅ 로그로 보기

            return responseBody;
        } catch (Exception e) {
            log.error("카카오페이 환불 실패", e);
            return Map.of("error", "exception");
        }
    }
    // public boolean refund(String tid, int cancelAmount) {
    // try {
    // HttpHeaders headers = new HttpHeaders();
    // headers.set("Authorization", "SECRET_KEY " + secretKey);
    // headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

    // MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
    // body.add("cid", cid); // 테스트: "TCSUBSCRIP" 또는 일반 결제 "TC0ONETIME"
    // body.add("tid", tid);
    // body.add("cancel_amount", String.valueOf(cancelAmount));
    // body.add("cancel_tax_free_amount", "0");

    // HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body,
    // headers);

    // ResponseEntity<Map> response = restTemplate.postForEntity(
    // "https://open-api.kakaopay.com/online/v1/payment/cancel",
    // request,
    // Map.class);

    // return response.getStatusCode().is2xxSuccessful();
    // } catch (Exception e) {
    // log.error("카카오페이 환불 실패", e);
    // return false;
    // }
    // }

}

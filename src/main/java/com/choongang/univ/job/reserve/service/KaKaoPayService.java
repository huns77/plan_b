package com.choongang.univ.job.reserve.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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
    public Map<String, Object> popKakao() {
        // RestTemplate restTemplate = new RestTemplate();

        // 1. Header
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("partner_order_id", "donation_001");
        body.put("partner_user_id", "anonymous_donor");
        body.put("item_name", "강의실 예약 결제");
        body.put("quantity", 1);
        body.put("total_amount", 15000);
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
    public Map<String, Object> kakaoPayApprove(String tid, String pgToken) {
        // RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("tid", tid);
        body.put("partner_order_id", "donation_001");
        body.put("partner_user_id", "anonymous_donor");
        body.put("pg_token", pgToken);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);


        String url = "https://open-api.kakaopay.com/online/v1/payment/approve";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    private HttpHeaders getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "DEV9B33DE734B8A86016D30998EBC3236202A8D3");
        headers.set("Content-type", "application/json");

        return headers;
    }    
}

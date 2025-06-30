package com.choongang.univ.kakao.pay.service;

import com.choongang.univ.kakao.pay.dto.KakaoPayApproveRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayApproveResponseDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyResponseDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service
@RequiredArgsConstructor
public class KakaoPayService {
    @Value("${kakao.pay.cid}")
    private String cid;

    @Value("${kakao.pay.secret-key}")
    private String secretKey;

    private final RestClient restClient;

    private final ObjectMapper objectMapper;

    private static final String KAKAO_PAY_HOST = "https://open-api.kakaopay.com";

    // 공통 헤더
    private RestClient.RequestBodySpec createKakaoPayRequest(String path) {
        // body 이전까지 설정후 메서드 체이닝 가능한 상태로 return
        return restClient.post()
                .uri(KAKAO_PAY_HOST + path)
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "SECRET_KEY " + secretKey);
    }

    public KakaoPayReadyResponseDto kakaoPayReady(KakaoPayReadyRequestDto request) {
        request.setCid(cid);

        String params;

        try {
            params = objectMapper.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return createKakaoPayRequest("/online/v1/payment/ready")
                .body(params)
                .retrieve()
                .body(KakaoPayReadyResponseDto.class);
    }

    public KakaoPayApproveResponseDto kakaoPayApprove(KakaoPayApproveRequestDto request) {
        request.setCid(cid);

        String params;

        try {
            params = objectMapper.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return createKakaoPayRequest("/online/v1/payment/approve")
                .body(params)
                .retrieve()
                .body(KakaoPayApproveResponseDto.class);
    }
}

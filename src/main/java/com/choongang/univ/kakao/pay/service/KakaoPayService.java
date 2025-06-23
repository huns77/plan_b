package com.choongang.univ.kakao.pay.service;

import com.choongang.univ.kakao.pay.dto.KakaoPayApproveRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayApproveResponseDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KakaoPayService {
    // TC0ONETIME
    @Value("${kakao.pay.cid}")
    private String cid;

    // Secret key(dev)
    @Value("${kakao.pay.secret-key}")
    private String secretKey;

    private final RestClient restClient;

    private static final String KAKAO_PAY_HOST = "https://kapi.kakao.com";

    // 결제 준비 시 생성된 tid를 저장하는 Map
    Map<String, String> tidMap = new HashMap<>();

    // 공통 헤더
    private RestClient.RequestBodySpec createKakaoPayRequest(String path) {
        // body 이전까지 설정후 메서드 체이닝 가능한 상태로 return
        return restClient.post()
                .uri(KAKAO_PAY_HOST + path)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .header("Authorization", "KakaoAK " + secretKey);
    }

    // TODO: 컨트롤러에서 requestDto의 필수 파라미터를 설정해서 넘겨야함
    public KakaoPayReadyResponseDto kakaoPayReady(KakaoPayReadyRequestDto requestDto) {
        requestDto.setCid(cid);

        KakaoPayReadyResponseDto response = createKakaoPayRequest("/v1/payment/ready")
                .body(requestDto) // 요청 본문 설정
                .retrieve()       // 응답 검색 시작
                .body(KakaoPayReadyResponseDto.class); // 응답을 DTO로 변환

        // 결제 승인 시 필요한 tid를 저장 (실제로는 DB에 partner_order_id와 함께 저장)
        tidMap.put(requestDto.getPartner_order_id(), response.getTid());

        return response;
    }

    public KakaoPayApproveResponseDto kakaoPayApprove(String partnerOrderId, String pgToken) {
        // 실제로는 DB에서 해당 partnerOrderId에 매칭되는 tid, partner_user_id 등을 가져와야 함
        String savedTid = "T1234567890123456789"; // DB에서 가져온 실제 tid (예시)
        String savedPartnerUserId = "user123"; // DB에서 가져온 실제 partner_user_id (예시)

        KakaoPayApproveRequestDto requestDto = KakaoPayApproveRequestDto.builder()
                .cid(cid)
                .tid(savedTid)
                .partner_order_id(partnerOrderId)
                .partner_user_id(savedPartnerUserId)
                .pg_token(pgToken)
                .build();

        KakaoPayApproveResponseDto response = createKakaoPayRequest("/v1/payment/approve")
                .body(requestDto)
                .retrieve()
                .body(KakaoPayApproveResponseDto.class);

        return response;
    }
}

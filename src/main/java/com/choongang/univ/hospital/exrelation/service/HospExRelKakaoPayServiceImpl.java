package com.choongang.univ.hospital.exrelation.service;


import com.choongang.univ.config.WebClientConfig;
import com.choongang.univ.hospital.dto.HospKakaoPayRequestDto;
import com.choongang.univ.hospital.dto.HospPaymentDto;
import com.choongang.univ.hospital.dto.KakaoApproveResponse;
import com.choongang.univ.hospital.dto.KakaoReadyResponse;
import com.choongang.univ.hospital.exrelation.mapper.HospExRelSqlMapper;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospExRelKakaoPayServiceImpl implements HospExRelKakaoPayService {


    private final WebClient kakaoWebClient;   // ← 여기
    private final HospExRelSqlMapper hospExRelSqlMapper;

    @Value("${kakao.api.cid}")
    private String cid;

    @Value("${kakao.pay.secret}")
    private String secret;

    @Override
    public KakaoReadyResponse kakaoPayReady(int receiptId, int amount) {
        return kakaoWebClient.post()
                .uri("https://kapi.kakao.com/v1/payment/ready")
                .header("Authorization", "KakaoAK " + secret)
                .header("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8")
                .body(BodyInserters.fromFormData("cid", cid)
                        .with("partner_order_id", String.valueOf(receiptId))
                        .with("partner_user_id",  "user_" + receiptId)
                        .with("item_name",        "진료비")
                        .with("quantity",         "1")
                        .with("total_amount",     String.valueOf(amount))
                        .with("tax_free_amount",  "0")
                        .with("approval_url",     "http://localhost:8080/hosp/exrelation/kakaoPayApprove?receiptId=" + receiptId)
                        .with("cancel_url",       "http://localhost:8080/payment-result?paymentStatus=cancel")
                        .with("fail_url",         "http://localhost:8080/payment-result?paymentStatus=fail")
                )
                .retrieve()
                .bodyToMono(KakaoReadyResponse.class)
                .block();
    }

    @Transactional
    public KakaoApproveResponse kakaoPayApprove(int receiptId, String tid, String pgToken) {
        // 이 시점에 hosp_payment 테이블에 receiptId만 insert
        HospPaymentDto hospPaymentDto = new HospPaymentDto();
        hospPaymentDto.setMethod("KAKAO");
        hospPaymentDto.setReceiptId(receiptId);
        hospExRelSqlMapper.insertPayment(hospPaymentDto);

        return kakaoWebClient.post()
                .uri("https://kapi.kakao.com/v1/payment/approve")
                .header("Authorization", "KakaoAK " + secret)
                .header("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8")
                .body(BodyInserters.fromFormData("cid", cid)
                        .with("tid", tid)
                        .with("partner_order_id", String.valueOf(receiptId))
                        .with("partner_user_id", "user_" + receiptId)
                        .with("pg_token", pgToken)
                )
                .retrieve()
                .bodyToMono(KakaoApproveResponse.class)
                .block();
    }

}
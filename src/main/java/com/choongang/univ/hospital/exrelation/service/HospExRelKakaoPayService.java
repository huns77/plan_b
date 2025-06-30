package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospKakaoPayRequestDto;
import com.choongang.univ.hospital.dto.KakaoApproveResponse;
import com.choongang.univ.hospital.dto.KakaoReadyResponse;
import reactor.core.publisher.Mono;

public interface HospExRelKakaoPayService {
    /**
     * @param receiptId  영수증 ID
     * @param amount     결제 금액
     * @return           카카오페이 결제 페이지 URL
     */
    KakaoReadyResponse kakaoPayReady(int receiptId, int amount);
    KakaoApproveResponse kakaoPayApprove(int receiptId, String tid, String pgToken);
}

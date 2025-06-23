package com.choongang.univ.kakao.pay.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class KakaoPayApproveRequestDto {
    private String cid; // 가맹점 코드 (필수)
    private String tid; // 결제 고유 번호 (결제 준비 응답으로 받은 값, 필수)
    private String partner_order_id; // 가맹점 주문번호 (결제 준비 요청 시 보낸 값, 필수)
    private String partner_user_id; // 가맹점 회원 ID (결제 준비 요청 시 보낸 값, 필수)
    private String pg_token; // 결제승인 요청을 인증하는 토큰 (사용자 결제 완료 후 redirect_url로 전달, 필수)
}

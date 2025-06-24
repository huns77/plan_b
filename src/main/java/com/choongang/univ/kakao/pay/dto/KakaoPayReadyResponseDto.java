package com.choongang.univ.kakao.pay.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class KakaoPayReadyResponseDto {
    private String tid; // 결제 고유 번호 (20자)
    private String next_redirect_app_url; // 모바일 앱에서 카카오톡 결제 페이지 Redirect URL
    private String next_redirect_mobile_url; // 모바일 웹에서 카카오톡 결제 페이지 Redirect URL
    private String next_redirect_pc_url; // PC 웹에서 카카오톡 결제 페이지 Redirect URL
    private String created_at; // 결제 준비 요청 시각
}

package com.choongang.univ.hospital.dto;

import lombok.Data;

// 준비 응답용 DTO
@Data
public class KakaoReadyResponse {
    private String tid;
    private String next_redirect_pc_url;
    // 기타 필드(금액, 카테고리 등) 필요 시 추가
}
package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class JobKakaoPayReadyResponse {
    private String tid;
    private String next_redirect_pc_url;
    private String created_at;
}

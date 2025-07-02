package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class RefundRequestDto {

    private String tid;
    private int cancelAmount;
    private int cancelTaxFreeAmount; // 0원 예정
    private int reserveId;

}

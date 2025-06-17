package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPaymentDetailDto {
    private int id;
    private int receiptId;
    private String method;
    private LocalDateTime createdAt;
}

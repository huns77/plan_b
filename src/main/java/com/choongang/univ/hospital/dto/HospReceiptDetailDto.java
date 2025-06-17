package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospReceiptDetailDto {
    private int id;
    private int dxId;
    private double amount;
    private LocalDateTime createdAt;

    private HospPaymentDto hospPaymentDto;
}

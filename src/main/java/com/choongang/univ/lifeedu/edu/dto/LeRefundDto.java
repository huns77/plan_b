package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeRefundDto {
    private Integer id;
    private Integer paymentId;
    private String bankName;
    private String bankAccount;
    private String reason;
    private String status;
    private LocalDateTime processedAt;
    private LocalDateTime createdAt;
}

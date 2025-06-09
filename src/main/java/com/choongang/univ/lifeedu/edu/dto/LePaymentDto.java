package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LePaymentDto {
    private Integer id;
    private Integer enrollmentId;
    private String bankName;
    private String bankAccount;
    private String status;
    private LocalDateTime paidAt;
    private LocalDateTime createdAt;
}

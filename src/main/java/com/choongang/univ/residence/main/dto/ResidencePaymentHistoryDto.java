package com.choongang.univ.residence.main.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class ResidencePaymentHistoryDto {
    private Integer id;
    private Integer applicationId;
    private String paid;
    private LocalDateTime paidAt;
    private String tid;
    private Integer amount;
    private String pgToken;
}
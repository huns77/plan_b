package com.choongang.univ.residence.main.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class ResidencePaymentHistoryDto {
    private int id;
    private int applicationId;
    private String paid;
    private LocalDateTime paidAt;
    private String tid;
    private int amount;
    private String pgToken;
}
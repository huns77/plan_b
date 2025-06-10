package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidencePaymentHistoryDto {
    private int id;
    private int applicationId;
    private String paid;
    private LocalDateTime createdAt;
}
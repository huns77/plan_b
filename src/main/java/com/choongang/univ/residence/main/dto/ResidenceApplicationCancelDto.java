package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancelDto {
    private int id;
    private int applicationId;
    private String status;
    private String reason;
    private LocalDateTime createdAt;
}
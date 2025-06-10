package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerIndustryMiddleSectorDto {
    private int id;
    private int sectorId;
    private String middleSectorName;
    private LocalDateTime createdAt;
}

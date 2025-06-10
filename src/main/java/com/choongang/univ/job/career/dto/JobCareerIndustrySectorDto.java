package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerIndustrySectorDto {
    private int id;
    private String sectorName;
    private LocalDateTime createdAt;

}

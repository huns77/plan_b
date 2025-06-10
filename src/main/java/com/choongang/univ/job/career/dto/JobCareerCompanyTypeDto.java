package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerCompanyTypeDto {
    private int id;
    private String typeName;
    private LocalDateTime createdAt;
}

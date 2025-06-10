package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerMiddleWorkCategoryDto {
    private int id;
    private int majorCategoryId;
    private String name;
    private LocalDateTime createdAt;
}

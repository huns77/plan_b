package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerRegionMajorCategoryDto {
    private int id;
    private String name;
    private LocalDateTime createdAt;
}

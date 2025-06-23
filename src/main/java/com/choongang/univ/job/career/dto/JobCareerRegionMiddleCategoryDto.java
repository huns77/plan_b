package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerRegionMiddleCategoryDto {
    private int id;
    private int regionMajorCategoryId;
    private String name;
    private LocalDateTime createdAt;

}

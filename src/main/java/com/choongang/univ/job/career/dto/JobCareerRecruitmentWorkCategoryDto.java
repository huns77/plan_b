package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerRecruitmentWorkCategoryDto {
    private int id;
    private int recruitmentId;
    private int middleWorkCategoryId;
    private LocalDateTime createdAt;
}

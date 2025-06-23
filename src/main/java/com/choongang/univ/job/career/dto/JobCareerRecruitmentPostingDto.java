package com.choongang.univ.job.career.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class JobCareerRecruitmentPostingDto {
    private int id;
    private int externalCompanyId;
    private int employmentTypeId;
    private int regionMiddleCategoryId;
    private String title;
    private LocalDate applyDeadline;
    private int recruitCount;
    private String jobDescription;
    private String address;
    private String qualification;
    private String preference;
    private int weeklyWorkDays;
    private LocalTime workStartTime; // 타입 확인 필요
    private LocalTime workEndTime; // 타입 확인 필요
    private String salaryType;
    private int salary;
    private String benefit;
    private String etcInfo;
    private String link;
    private String originalFilename;
    private String isEnd;
    private int readCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

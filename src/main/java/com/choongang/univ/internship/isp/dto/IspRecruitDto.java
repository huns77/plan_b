package com.choongang.univ.internship.isp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class IspRecruitDto {
    private int id;
    private int exRelationId;
    private String title;
    private String managerName;
    private String managerPhone;
    private String managerEmail;
    private String major;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private int recruitCount;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;    
}

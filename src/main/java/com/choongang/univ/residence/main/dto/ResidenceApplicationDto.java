package com.choongang.univ.residence.main.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class ResidenceApplicationDto {
    private Integer id;
    private Integer studentId;
    private Integer roomRecruitId;
    private String address;
    private String requirement;
    private String applicationStatus;
    private String applicationPassed;
    private Double gpa;
    private Integer gpaScore;
    private Double distance;
    private Integer distanceScore;
    private LocalDateTime createdAt;
}
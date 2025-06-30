package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

import java.time.LocalDateTime;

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
    private LocalDateTime createdAt;
}
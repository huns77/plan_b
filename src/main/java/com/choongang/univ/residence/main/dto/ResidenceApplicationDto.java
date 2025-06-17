package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationDto {
    private int id;
    private int studentId;
    private int roomRecruitId;
    private String address;
    private String requirement;
    private String applicationStatus;
    private String applicationPassed;
    private String applicationCanceled;
    private double gpa;
    private int gpaScore;
    private double distance;
    private int distanceScore;
    private LocalDateTime createdAt;
}
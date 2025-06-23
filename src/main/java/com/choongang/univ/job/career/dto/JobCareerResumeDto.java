package com.choongang.univ.job.career.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerResumeDto {
    private int id;
    private int studentId;
    private String title;
    private String name;
    private LocalDate birth; // DATE 타입은 LocalDate로 매핑
    private String phone;
    private String email;
    private String address;
    private String gender;
    private String imageLink;
    private String originalImagename;
    private String motivation;
    private String personality;
    private String skill;
    private String careerActivity;
    private String license;
    private String awardsLog;
    private String workExperience;
    private String careerPlan;
    private String etcComments;
    private String fileLink;
    private String originalFilename;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCounselorDto {
    private int id;
    private String name;
    private String phone;
    private String gender;
    private String shortIntro;
    private String profileImage;
    private String careerDetail;
    private String licenseInfo;
    private String education;
    private String availableTime;
    private String counselLocation;
    private String interview;
    private Boolean isActive;
    private LocalDateTime createdAt;
}

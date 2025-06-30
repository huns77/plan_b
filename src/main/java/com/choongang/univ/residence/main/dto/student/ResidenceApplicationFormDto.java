package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

@Data
public class ResidenceApplicationFormDto {
    private Integer roomRecruitId;
    private String address;
    private String requirement;
    private Double gpa;
}
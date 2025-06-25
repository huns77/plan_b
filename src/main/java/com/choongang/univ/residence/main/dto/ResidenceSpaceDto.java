package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceSpaceDto {
    private int id;
    private String name;
    private String location;
    private String openTime;
    private String holiday;
    private String phoneNo;

    private LocalDateTime createdAt;
    private String imagePath;
}   
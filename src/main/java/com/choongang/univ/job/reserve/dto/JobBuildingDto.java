package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class JobBuildingDto {

    private int id;
    private String name;
    private int collegeId;
    private String address;
    private String img;
    private double latitude;   // ← 위도
    private double longitude;  // ← 경도
}

package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class JobBuildingDto {

    private int id;
    private String name;
    private int collegeId;
    private String address;
    private String img;
    private float latitude;   // ← 위도
    private float longitude;  // ← 경도
}

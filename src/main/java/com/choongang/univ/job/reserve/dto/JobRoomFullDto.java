package com.choongang.univ.job.reserve.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobRoomFullDto {

    // 강의실 정보
    private int id;
    private String name;
    private int capacity;
    private String imgLink;
    private String status;
    private int facilityFee;
    private String description;
    private String roomFloor;
    private String type; // 지워야함
    private String area;
    private String hori;
    private String vert;
    private String height;
    private String note;
    private LocalDateTime createdAt;

    // 건물 정보
    private int buildingId;
    private String buildingName;
    private String buildingAddress;

    // 단과대학 정보
    private int collegeId;
    private String collegeName;
        
}

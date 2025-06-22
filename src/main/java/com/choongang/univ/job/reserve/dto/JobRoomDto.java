package com.choongang.univ.job.reserve.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobRoomDto {

    private int id;
    private int buildingId;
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

}

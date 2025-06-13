package com.choongang.univ.job.reserve.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobRoomDto {

    private int id;
    private int buildingId;
    private String name;
    private int capacity;
    private String img;
    private String floor;
    private String type;
    private LocalDateTime createdAt;

}

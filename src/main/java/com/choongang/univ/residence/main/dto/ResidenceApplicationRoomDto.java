package com.choongang.univ.residence.main.dto;

import lombok.Data;

@Data
public class ResidenceApplicationRoomDto {
    private int id;
    private int roomTypeId;
    private int applicationScheduleId;
    private int capacity;
    private String gender;
    private int fee;
}
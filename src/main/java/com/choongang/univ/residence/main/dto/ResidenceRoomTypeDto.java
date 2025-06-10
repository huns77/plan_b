package com.choongang.univ.residence.main.dto;

import lombok.Data;

@Data
public class ResidenceRoomTypeDto {
    private int id;
    private int capacity;
    private String gender;
    private String roomSize;
    private String roomContent;
}
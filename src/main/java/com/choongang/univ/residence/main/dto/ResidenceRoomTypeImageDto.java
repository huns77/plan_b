package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceRoomTypeImageDto {
    private int id;
    private int roomTypeId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceBuildingImageDto {
    private int id;
    private int buildingId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
package com.choongang.univ.residence.main.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResidenceBuildingImageDto {
    private int id;
    private int buildingId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
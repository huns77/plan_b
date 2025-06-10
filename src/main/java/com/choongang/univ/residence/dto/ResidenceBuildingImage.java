package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceBuildingImage {
    private int id;
    private int buildingId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
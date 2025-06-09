package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceBuildingImage {
    private Integer id;
    private Integer buildingId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
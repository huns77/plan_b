package com.choongang.univ.residence.main.dto;

import lombok.Data;

@Data
public class ResidenceRoomByBuildingDto {
    private int buildingId;
    private int totalStudentByBuilding;
    private String genderDisplay;
}

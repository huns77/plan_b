package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceBuildingDto {
    private int id;
    private String administratorId;
    private String name;
    private String address;
    private int groundFloors;
    private int basementFloors;
    private LocalDateTime createdAt;
}
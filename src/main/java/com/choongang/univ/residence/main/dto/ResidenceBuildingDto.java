package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ResidenceBuildingDto {
    private int id;
    private int administratorId;
    private String name;
    private String address;
    private int groundFloors;
    private int basementFloors;
    private List<Integer> floorRoomCounts; // 층별 호실 수
    private LocalDateTime createdAt;
}
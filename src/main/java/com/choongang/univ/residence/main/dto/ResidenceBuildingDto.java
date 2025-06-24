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
    private List<Integer> floorRoomCounts; // 층별 호실 수 (삽입용)
    private List<ResidenceRoomDto> rooms; // 건물에 해당하는 방들 (조회용)
    private List<ResidenceBuildingImageDto> images; // 건물에 해당하는 이미지들 (조회용)
    private LocalDateTime createdAt;
}
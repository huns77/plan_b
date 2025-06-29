package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ResidenceStatsDto {
    private int totalBuildings;
    private int totalRooms;
    private int cumulativeResidents;
    private int totalApplications;
    private Map<String, Integer> applicationStatus;
    private Map<String, Integer> applicationPassed;
    private Map<String, Integer> genderApplications;
    private List<Map<String, Object>> roomTypeCounts;
    private int availableRooms;
    private List<Map<String, Object>> buildingRoomCounts;
    private Map<String, Integer> paymentStatus;
    private Long totalPaidAmount;
}

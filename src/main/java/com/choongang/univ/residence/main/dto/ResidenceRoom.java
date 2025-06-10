package com.choongang.univ.residence.main.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoom {
    private int id;
    private int buildingId;
    private int roomTypeId;
    private int number;
    private int floors;
    private LocalDateTime createdAt;
}
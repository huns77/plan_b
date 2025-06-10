package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceBuilding {
    private Integer id;
    private String administratorId;
    private String name;
    private String address;
    private Integer groundFloors;
    private Integer basementFloors;
    private LocalDateTime createdAt;
}
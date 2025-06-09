package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoom {
    private Integer id;
    private Integer buildingId;
    private Integer roomTypeId;
    private Integer number;
    private Integer floors;
    private LocalDateTime createdAt;
}
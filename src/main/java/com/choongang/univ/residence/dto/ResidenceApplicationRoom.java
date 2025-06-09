package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationRoom {
    private Integer id;
    private Integer roomTypeId;
    private Integer applicationScheduleId;
    private Integer capacity;
    private String gender;
    private Integer fee;
}
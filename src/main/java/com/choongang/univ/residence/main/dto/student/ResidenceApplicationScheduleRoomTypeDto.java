package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationScheduleRoomTypeDto {
    private Integer id;
    private Integer scheduleId;
    private String scheduleName;
    private Integer year;
    private String term;
    private LocalDateTime applicationStartDate;
    private LocalDateTime applicationEndDate;
    private LocalDateTime stayStartDate;
    private LocalDateTime stayEndDate;
    private Integer roomTypeId;
    private Integer capacity;
    private String gender;
    private String roomSize;
    private String roomContent;
    private Integer fee;
}
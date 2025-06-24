package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationScheduleDto {
    private int id;
    private int administratorId;
    private int year;
    private String term;
    private String name;
    private LocalDateTime stayStartDate;
    private LocalDateTime stayEndDate;
    private LocalDateTime applicationStartDate;
    private LocalDateTime applicationEndDate;
    private LocalDateTime cancelStayStartDate;
    private LocalDateTime cancelStayEndDate;
    private LocalDateTime applicationResultStartDate;
    private LocalDateTime applicationResultEndDate;
    private LocalDateTime assignmentResultStartDate;
    private LocalDateTime assignmentResultEndDate;
    private LocalDateTime createdAt;
    private String hasInfo; // 조회용 (DB에는 없음)
}
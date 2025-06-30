package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationScheduleDto {
    private Integer id;
    private String name;
    private Integer year;
    private String term;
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
}
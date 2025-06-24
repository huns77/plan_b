package com.choongang.univ.residence.main.dto.search;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationSearchDto {
    private Integer id;

    private Integer scheduleId;
    private Integer scheduleYear;
    private String scheduleTerm;
    private String scheduleName;

    private Integer roomTypeId;
    private String roomTypeName;

    private String applicationStatus;
    private String applicationPassed;

    private Double gpa;
    private Integer gpaScore;
    private Double distance;
    private Integer distanceScore;
    private LocalDateTime createdAt;

    private String isAssigned;
    private String isCanceled;

    private Integer index;
    private Integer limit;
}
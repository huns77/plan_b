package com.choongang.univ.job.consult.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CounselHistoryDto {
    private String counselorName;
    private String counselType;
    private LocalDate counselDate;
    private String counselWay;
    private String counselState;
    private String counselLocation;
    private Double rating;
    private String review;
}

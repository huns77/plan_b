package com.choongang.univ.job.consult.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselReservationDto {
    private int id;
    private int requestId;
    private int studentId;
    private String counseltypeName;
    private String counselorName;
    private LocalDate counselDate;
    private LocalDateTime counselTime;
    private String counselState;
    private String counselorComment;
    private LocalDateTime createdAt;
}

package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarDeleteDto {
    private int id;
    private int seminarId;
    private String rejectReason;
    private String status;
    private String memo;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
    
}

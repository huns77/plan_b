package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class InternshipSeminarApplicationDto {
    private int id;
    private int studentId;
    private int seminarId;
    private String status;
    private LocalDateTime attendedAt; //상태 처리 시간
    private LocalDateTime createdAt;
}
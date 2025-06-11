package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspInternshipStudentScoreDto {
    private int id;
    private int internshipStudentId;
    private int score;
    private LocalDateTime createdAt;
}

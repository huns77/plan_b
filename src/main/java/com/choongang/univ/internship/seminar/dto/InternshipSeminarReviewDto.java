package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarReviewDto {
    private int id;
    private int seminarApplicationId;
    private int score;
    private String status;
    private String seminarContent;
    private String managerContent;
    private LocalDateTime createdAt;
}

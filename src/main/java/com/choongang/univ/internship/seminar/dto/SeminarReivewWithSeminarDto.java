package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class SeminarReivewWithSeminarDto {
    private int id;
    private int seminarApplicationId;
    private int score;
    private String seminarContent;
    private String managerContent;
    private LocalDateTime createdAt;

    private int seminarId;
    private String seminarTitle;
    private String managerName;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}

package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringReviewDto {
    private int id;
    private int mentoringInfoId;
    private int score;
    private String content;
    private int writerId;
    private int targetId;
    private String reviewImg;
    private LocalDateTime createdAt;
}

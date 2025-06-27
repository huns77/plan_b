package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramReviewDto {
    private int reviewId;
    private int programId;
    private int applyId;
    private int studentId;
    private int rating;
    private String instructorSatisfaction;
    private String contentSatisfaction;
    private String deliverySatisfaction;
    private String reviewContent;
    private String isVisible;
    private LocalDateTime createdAt;
}

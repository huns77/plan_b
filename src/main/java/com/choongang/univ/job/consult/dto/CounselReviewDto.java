package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselReviewDto {
    private int id;
    private int counselRequestId;
    private Double counselorRating;
    private String teacherRating;
    private String contentRating;
    private String comment;
    private LocalDateTime createdAt;
}

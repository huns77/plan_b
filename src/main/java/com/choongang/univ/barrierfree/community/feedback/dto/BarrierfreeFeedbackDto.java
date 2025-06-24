package com.choongang.univ.barrierfree.community.feedback.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BarrierfreeFeedbackDto {
    private int id;
    private int studentId;
    private int categoryId;
    private String title;
    private String content;
    private int isSecret;
    private LocalDateTime createdAt;
}
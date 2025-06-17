package com.choongang.univ.barrierfree.community.feedback.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BarrierfreeFeedbackAnswer {
    private int id;
    private int adminId;
    private int feedbackId;
    private String content;
    private LocalDateTime createdAt;
}

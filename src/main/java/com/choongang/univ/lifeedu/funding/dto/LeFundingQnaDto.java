package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingQnaDto {
    private int id;
    private int fundingId;
    private int studentId;
    private String question;
    private LocalDateTime createdAt;
    private boolean isPrivate;
    private String answer;
    private LocalDateTime answeredAt;
    private boolean isAnswerDeleted;
}

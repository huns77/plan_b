package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class QuestionDto {
    private int id;
    private String questionContent;
    private LocalDateTime createdAt;
}

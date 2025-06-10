package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeQuestionDto {
    private Integer id;
    private Integer examId;
    private Integer questionNumber;
    private String questionContent;
    private String answer;
    private Integer score;
    private LocalDateTime createdAt;
}

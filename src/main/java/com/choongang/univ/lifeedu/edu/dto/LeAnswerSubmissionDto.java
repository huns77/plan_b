package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeAnswerSubmissionDto {
    private Integer id;
    private Integer enrollmentId;
    private Integer questionId;
    private String answer;
    private LocalDateTime createdAt;
}

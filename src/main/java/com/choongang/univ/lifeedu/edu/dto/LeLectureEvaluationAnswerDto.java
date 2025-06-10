package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLectureEvaluationAnswerDto {
    private Integer id;
    private Integer lectureEvaluationQuestionId;
    private Integer enrollmentId;
    private Integer score;
    private String content;
    private LocalDateTime createdAt;
}

package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLectureEvaluationQuestionDto {
    private Integer id;
    private Integer lectureId;
    private Integer number;
    private String content;
    private LocalDateTime createdAt;
}

package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MindPostitDto {
    private Integer id;
    private Integer studentId;
    private Integer questionId;
    private String nickname;
    private String memoComment;
    private String color;
    private Boolean isAnonymous;
    private Boolean isPublic;
    private LocalDateTime createdAt;
}

package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MindPostitDto {
    private int id;
    private int studentId;
    private int questionId;
    private String nickname;
    private String memoComment;
    private boolean isAnonymous;
    private boolean isPublic;
    private LocalDateTime createdAt;
}

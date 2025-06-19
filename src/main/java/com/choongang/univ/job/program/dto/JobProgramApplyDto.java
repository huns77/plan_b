package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramApplyDto {
    private int applyId;
    private int programId;
    private int studentId;
    private String phone;
    private String email;
    private String applyStatus;
    private String isCompleted;
    private String agreedToPrivacy;
    private LocalDateTime createdAt;
}

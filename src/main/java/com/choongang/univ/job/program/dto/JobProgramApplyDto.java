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
    private String agreedToPrivacy;

    private String isCompleted; // 출석률 80% 이상 수료 여부
    private String hasWrittenReview; // 후기 작성 여부
    
    private LocalDateTime createdAt;
}

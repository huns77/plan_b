package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerApplicationDto {
    private int id;
    private int recruitmentId;
    private int resumeId;
    private String isRead;
    private String applyResult;
    private String isNotificationRead;
    private LocalDateTime createdAt;

}

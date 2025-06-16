package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AdminApproveLogDto {
    private int logId;
    private int ideaId;
    private int adminId;
    private String adminApprovaLog;
    private String returnReason;
    private LocalDateTime createdAt;
}

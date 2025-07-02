package com.choongang.univ.job.idea.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MyParticipationIdeaDto {
    private int ideaId;
    private String title;
    private String mainImageUrl;
    private LocalDate startDate;
    private LocalDate endDate;
    private int viewCount;
    private int likeCount;
    private int participationCount;
    private String adminApprovalStatus;
    private int participatedCount;
}

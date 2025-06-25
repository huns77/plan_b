package com.choongang.univ.job.idea.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MyIdeaDto {
    private int ideaId;
    private int studentId;
    private String title;
    private String adminApprovalStatus;
    private LocalDate starDate;
    private LocalDate endDate;
    private int viewCount;
    private String mainImageUrl;
}

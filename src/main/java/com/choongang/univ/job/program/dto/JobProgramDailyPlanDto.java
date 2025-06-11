package com.choongang.univ.job.program.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class JobProgramDailyPlanDto {
    private int dailyPlanId;
    private int programId;
    private int dayNumber;
    private LocalDate exactDate;
    private LocalTime beginsAt;
    private LocalTime endsAt;
    private String detailPlanTitle;
    private String detailPlanExplain;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

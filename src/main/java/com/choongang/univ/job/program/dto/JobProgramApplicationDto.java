package com.choongang.univ.job.program.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class JobProgramApplicationDto {
    private int applyId;
    private int programId;
    private String programTitle;
    private LocalDate runStartDate;
    private LocalDate runEndDate;
    private String isRunning;
    private String isEnded;
    private String isCompleted;  // 'Y' or 'N'
    private String isReviewed;   // 'Y' or 'N'

}

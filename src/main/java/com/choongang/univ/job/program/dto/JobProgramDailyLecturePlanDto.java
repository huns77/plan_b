package com.choongang.univ.job.program.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramDailyLecturePlanDto {
    private int dailyLectureId;
    private int programId;
    private int lectureRound;
    private LocalDate attendanceDate;
    private String lectureTitle;
    private String lectureDescription;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

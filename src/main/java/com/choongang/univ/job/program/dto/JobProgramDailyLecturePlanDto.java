package com.choongang.univ.job.program.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class JobProgramDailyLecturePlanDto {
    private int dailyLectureId;
    private int programId;
    private String name;
    private String Id;
    private int lectureRound;
    private LocalDate attendanceDate;
    private LocalTime dailyBeginsAt;
    private LocalTime dailyEndsAt;
    private String detailLectureTitle;
    private String detailLectureDescription;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

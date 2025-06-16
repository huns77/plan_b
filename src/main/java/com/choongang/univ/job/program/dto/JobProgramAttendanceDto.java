package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramAttendanceDto {
    private int attendanceId;
    private int studentId;
    private int dailyLectureId;
    private String statusCode;
    private String attendanceNote;
    private LocalDateTime createdAt;
}

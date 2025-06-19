package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramAttendanceDto {
    private int programId; // 회차 없이 프로그램 기준으로 하느라 당분간 추가
    private int attendanceId;
    private int studentId;
    private int dailyLectureId;
    private String statusCode;
    private String attendanceNote;
    private LocalDateTime createdAt;
}

package com.choongang.univ.job.program.dto;

import java.util.List;

import lombok.Data;

@Data
public class JobProgramAttendanceFormDto {
    private int programId;
    private int dailyLectureId;
    private List<JobProgramAttendanceDto> attendanceList;
}

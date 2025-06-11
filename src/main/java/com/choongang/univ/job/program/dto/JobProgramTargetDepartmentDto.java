package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramTargetDepartmentDto {
    private int targetDepartmentId;
    private int programId;
    private int departmentId;
    private LocalDateTime createdAt;
}

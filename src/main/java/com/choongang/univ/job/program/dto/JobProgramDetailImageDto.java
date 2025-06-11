package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramDetailImageDto {
    private int DetailImageId;
    private int programId;
    private String DetailImagePath;
    private LocalDateTime createdAt;
}

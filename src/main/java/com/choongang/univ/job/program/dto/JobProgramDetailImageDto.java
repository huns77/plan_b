package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramDetailImageDto {
    private int detailImageId;
    private int programId;
    private String detailImagePath;
    private LocalDateTime createdAt;
}

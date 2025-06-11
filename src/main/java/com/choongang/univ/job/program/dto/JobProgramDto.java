package com.choongang.univ.job.program.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class JobProgramDto {
    private int programId;
    private int categoryId;
    private String programTitle;
    private LocalDateTime applyStartDate;
    private LocalDateTime applyEndDate;
    private LocalDate runStartDate;
    private LocalDate runEndDate;
    private String runLocation;
    private String isMajorUnlimited;
    private String isGradeUnlimited;
    private int recruitLimitCount;
    private String isHighlight;
    private int programViewCount;
    private String thumbnailPath;
    private String contactName;
    private String contactEmail;
    private String contactPhone;
    private LocalDateTime createdAt;

    private List<JobProgramDetailImageDto> detailImageList;
}

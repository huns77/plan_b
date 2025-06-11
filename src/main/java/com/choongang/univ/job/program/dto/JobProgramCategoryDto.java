package com.choongang.univ.job.program.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobProgramCategoryDto {
    private int categoryId;
    private String categoryName;
    private String categoryExplain;
    private LocalDateTime createdAt;
}

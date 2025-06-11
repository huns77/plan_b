package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class recommendLinkCategoryDto {
    private int id;
    private String name;
    private LocalDateTime createdAt;
}

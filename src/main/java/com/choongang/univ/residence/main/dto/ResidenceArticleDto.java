package com.choongang.univ.residence.main.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceArticleDto {
    private int id;
    private int categoryId;
    private String content;
    private LocalDateTime createdAt;
}

package com.choongang.univ.residence.convenience.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceConvenienceArticleDto {
    private int id;
    private int adminId;
    private String adminName;
    private String title;
    private String content;
    private int readCount;
    private LocalDateTime createdAt;

    private boolean newArticle;
    private String formattedCreatedAt;
}

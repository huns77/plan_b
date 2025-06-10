package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketArticleDto {
    private int id;
    private int studentId;
    private String boardCategory;
    private String title;
    private String content;
    private String imageAddress;
    private int readCount;
    private LocalDateTime createdAt;
}

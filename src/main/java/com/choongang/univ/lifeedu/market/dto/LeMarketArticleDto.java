package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketArticleDto {
    private Integer id;
    private Integer studentId;
    private String boardCategory;
    private String title;
    private String content;
    private String imageAddress;
    private Integer viewCount;
    private LocalDateTime createdAt;
}

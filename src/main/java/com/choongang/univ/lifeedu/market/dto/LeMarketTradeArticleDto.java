package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketTradeArticleDto {
    private int id;
    private int studentId;
    private String category;
    private String imageAddress;
    private String title;
    private String content;
    private String status;
    private int price;
    private LocalDateTime createdAt;
    private int readCount;
}

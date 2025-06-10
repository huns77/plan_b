package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketSaleArticleDto {
    private Integer id;
    private Integer studentId;
    private String category;
    private String status;
    private Integer price;
    private String address;
    private String content;
    private String imageAddress;
    private LocalDateTime createdAt;
}

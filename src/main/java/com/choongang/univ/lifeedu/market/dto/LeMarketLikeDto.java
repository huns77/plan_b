package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketLikeDto {
    private Integer id;
    private Integer studentId;
    private Integer saleArticleId;
    private LocalDateTime createdAt;
}

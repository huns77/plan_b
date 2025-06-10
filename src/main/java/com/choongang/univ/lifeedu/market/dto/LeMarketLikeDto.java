package com.choongang.univ.lifeedu.market.dto;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketLikeDto {
    private int id;
    private int studentId;
    private int saleArticleId;
    private LocalDateTime createdAt;
}

package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketCommentDto {
    private Integer id;
    private Integer articleId;
    private Integer studentId;
    private String content;
    private LocalDateTime createdAt;
}

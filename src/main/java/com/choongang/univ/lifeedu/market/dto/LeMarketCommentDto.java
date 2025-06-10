package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketCommentDto {
    private int id;
    private int articleId;
    private int studentId;
    private String content;
    private LocalDateTime createdAt;
}

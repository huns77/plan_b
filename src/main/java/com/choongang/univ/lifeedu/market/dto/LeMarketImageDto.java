package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketImageDto {
    private Integer id;
    private Integer articleId;
    private String filePath;
    private String fileType;
    private LocalDateTime uploadedAt;
}

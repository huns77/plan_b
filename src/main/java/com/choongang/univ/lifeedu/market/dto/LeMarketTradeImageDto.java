package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketTradeImageDto {
    private int id;
    private int articleId;
    private String filePath;
    private String fileType;
    private String originalFilename; //이거 추가하쟈아~~~
    private LocalDateTime uploadedAt;
}

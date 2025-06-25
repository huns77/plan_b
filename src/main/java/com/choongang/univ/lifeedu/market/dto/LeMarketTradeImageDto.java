package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketTradeImageDto {
    private int id;
    private int articleId;
    private String filePath; //location으로 변경 (강의대로)
    private String fileType; //이거 없어도 됨
    private String originalFilename; //이거 추가하쟈아~~~
    private LocalDateTime uploadedAt;
}

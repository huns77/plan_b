package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketMessageDto {
    private Integer id;
    private Integer saleArticleId;
    private Integer senderId;
    private Integer receiverId;
    private String content;
    private LocalDateTime createdAt;
    private Boolean senderStatus;
    private Boolean receiverStatus;
}

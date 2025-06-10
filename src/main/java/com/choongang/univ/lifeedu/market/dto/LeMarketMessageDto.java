package com.choongang.univ.lifeedu.market.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeMarketMessageDto {
    private int id;
    private int saleArticleId;
    private int senderId;
    private int receiverId;
    private String content;
    private LocalDateTime createdAt;
    private Boolean senderStatus;
    private Boolean receiverStatus;
}

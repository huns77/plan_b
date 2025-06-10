package com.choongang.univ.barrierfree.community.notice.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BarrierfreeNoticeDto {
    private int id;
    private int adminId;
    private String title;
    private String content;
    private int readCount;
    private boolean isTopNotice;
    private LocalDateTime createdAt;
}

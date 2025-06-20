package com.choongang.univ.lifeedu.notice.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeNoticeDto {
    private int id;
    private int adminId;
    private String title;
    private String content;
    private boolean isFixed;
    private int readCount;
    private LocalDateTime createdAt;
}

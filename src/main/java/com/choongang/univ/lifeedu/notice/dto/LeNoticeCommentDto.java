package com.choongang.univ.lifeedu.notice.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeNoticeCommentDto {
    private int id;
    private int noticeId;
    private int studentId;
    private String content;
    private LocalDateTime createdAt;
}

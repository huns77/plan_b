package com.choongang.univ.lifeedu.notice.dto;

import java.time.LocalDateTime;

public class LeNoticeCommentDto {
    private int id;
    private int noticeId;
    private int adminId;
    private String content;
    private LocalDateTime createdAt;
}

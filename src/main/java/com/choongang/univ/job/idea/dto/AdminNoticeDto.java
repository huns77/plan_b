package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AdminNoticeDto {
    private int noticeId;         // 공지 ID
    private int adminId;          // 작성자 관리자 ID
    private String title;         // 제목
    private String description;   // 내용
    private String image;         // 이미지 경로 (URL 또는 파일명)
    private LocalDateTime createdAt; // 등록일시
}

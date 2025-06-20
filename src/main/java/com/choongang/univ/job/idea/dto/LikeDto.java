package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LikeDto {
    private int likeId;           // 좋아요 PK (optional)
    private int ideaId;           // 어떤 아이디어에 눌렀는지
    private int studentId;        // 누가 눌렀는지
    private LocalDateTime createdAt; // 좋아요 누른 시각 (optional)

}

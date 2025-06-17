package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IdeaCommentDto {
    private int commentId;  // 댓글 ID (PK)
    private int ideaId; // 어떤 아이디어에 단 댓글인지
    private int studentId; // 댓글 작성자 (학생 PK)
    private String studentName; // 댓글 작성자 이름
    private String content;  // 댓글 내용
    private LocalDateTime createdAt; // 댓글 작성일시
}

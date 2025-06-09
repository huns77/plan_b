package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeQnaCommentDto {
    private Integer id;
    private Integer qnaId;
    private String content;
    private String authorType;
    private LocalDateTime createdAt;
}

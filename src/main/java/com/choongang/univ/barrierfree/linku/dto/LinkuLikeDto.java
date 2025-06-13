package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuLikeDto {
    private int id;
    private int linkuStudentId;
    private int articleId;
    private LocalDateTime createdAt;
}

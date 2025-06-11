package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuCommentDto {

    private int id;
    private int linkuArticleId;
    private int linkuStudentId;
    private String content;
    private LocalDateTime createdAt;    

}

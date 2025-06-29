package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuCommentDto {

    private int id;
    private int articleId;
    private int linkuStudentId;
    private int dsStudentId;
    private String content;
    private LocalDateTime createdAt;    

}

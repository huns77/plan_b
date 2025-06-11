package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuFileArticleDto {
    
    private int id;
    private int linkuArticleId;
    private String linkuImages;
    private LocalDateTime createdAt;

}

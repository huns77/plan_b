package com.choongang.univ.residence.convenience.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ResidenceConvenienceArticleCommentDto {
    private int id;           
    private int stuId;        
    private int artiId;       
    private String content;   
    private LocalDate createdAt;

    private String formattedCreatedAt;
    private String studentName;
}

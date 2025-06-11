package com.choongang.univ.internship.group.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CommentDto {
    
    private int id;
    private int groupId;
    private int studentId;
    private String content;
    private LocalDateTime createdAt;

}

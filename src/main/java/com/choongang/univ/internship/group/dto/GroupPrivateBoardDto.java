package com.choongang.univ.internship.group.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class GroupPrivateBoardDto {
   
    private int id;
    private int groupId;
    private int studentId;
    private String title;
    private String content;
    private int readCount;
    private LocalDateTime createdAt;

}

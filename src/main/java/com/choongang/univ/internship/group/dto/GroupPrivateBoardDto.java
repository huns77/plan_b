package com.choongang.univ.internship.group.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class GroupPrivateBoardDto {
   
    private int id;
    private int groupId;
    private int studentId;
    private String title;
    private String content;
    private int readCount;
    private LocalDate createdAt;

}

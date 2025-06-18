package com.choongang.univ.internship.group.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class GroupPrivateCommentDto {

    private int id;
    private int groupId;
    private int studentId;
    private int groupPrivateBoardId;
    private String content;
    private LocalDate createdAt;
}

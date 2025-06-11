package com.choongang.univ.internship.group.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class GroupPrivateComment {

    private int id;
    private int groupId;
    private int studentId;
    private int GroupPrivateBoardId;
    private String content;
    private LocalDate createdAt;
}

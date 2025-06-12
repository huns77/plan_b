package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuStudentDto {

    private int id;
    private int dsStudentId;
    private String nickname;
    private LocalDateTime createdAt;

}

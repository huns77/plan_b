package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuStudentTempDto {

    private int id;
    private int studentId;         // 학생번호
    private String nickname;    // 닉네임
    private LocalDateTime createdAt; // 닉네임 생성일

}

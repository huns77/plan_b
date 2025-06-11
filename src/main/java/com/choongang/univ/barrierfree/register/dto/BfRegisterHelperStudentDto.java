package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperStudentDto {
    private int id;
    private int findStdId;
    private int semesterId;
    private String fileLink;
    private String helperStatus;
    private LocalDateTime createdAt;
}

package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperStudentDto {
    public int id;
    public int findStdId;
    public int semesterId;
    public String fileLink;
    public String helperStatus;
    public LocalDateTime createdAt;
}

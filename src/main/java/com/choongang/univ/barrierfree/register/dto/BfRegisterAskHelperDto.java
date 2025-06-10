package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterAskHelperDto {
    public int id;
    public int dsId;
    public int semesterId;
    public String crrentStatus;
    public String fileLink;
    public LocalDateTime createdAt;
}

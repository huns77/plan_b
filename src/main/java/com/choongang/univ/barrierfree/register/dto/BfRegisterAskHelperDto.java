package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterAskHelperDto {
    private int id;
    private int dsId;
    private int semesterId;
    private String currentStatus;
    private String fileLink;
    private LocalDateTime createdAt;
}

package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperMatchingDto {
    private int id;
    private int dsRequestId;
    private int helperId;
    private int semesterId;
    private String matchingStatus;
    private String statusDetai;
    private LocalDateTime createdAt;
}

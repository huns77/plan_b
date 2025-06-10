package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperMatchingDto {

    public int id;
    public int dsRequestId;
    public int helperId;
    public int semesterId;
    public String matchingStatus;
    public String statusDetai;
    public LocalDateTime createdAt;
}

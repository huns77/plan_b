package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterMatchingCancelDto {
    private int id;
    private int matchingId;
    private String content;
    private LocalDateTime createdAt;
}

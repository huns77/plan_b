package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterMatchingAfterDto {
    public int id;
    public int matchingId;
    public String content;
    public LocalDateTime createdAt;
}

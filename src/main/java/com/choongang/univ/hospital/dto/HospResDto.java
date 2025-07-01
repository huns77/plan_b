package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospResDto {
    private int id;
    private int stdId;
    private int timeId;
    private boolean enter;
    private String comment;
    private LocalDateTime createdAt;
}

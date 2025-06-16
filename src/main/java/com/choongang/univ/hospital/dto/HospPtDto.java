package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPtDto {
    private int id;
//    private int resId;
//    private int regId;
    private boolean isEnter;
    private boolean isEr;
    private LocalDateTime createdAt;
    private int std_id;
    private double temp;
    private String comment;
}

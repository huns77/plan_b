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
    private boolean isCancel;
    private int docId;
    private int stdId;
    private double temp;
    private String comment;

    private LocalDateTime createdAt;
}

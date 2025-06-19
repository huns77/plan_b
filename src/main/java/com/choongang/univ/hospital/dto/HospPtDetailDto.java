package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPtDetailDto {
    private int id;
    private boolean isEnter;
    private boolean isEr;
    private boolean isCancel;
    private LocalDateTime createdAt;
    private int stdId;
    private int docId;
    private String comment;
    private double temp;

    private HospDxDetailDto hospDxDetailDto;
    private HospDocDto hospDocDto;
}

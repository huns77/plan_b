package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPtDetailDto {
    private int id;
    private int resId;
    private int regId;
    private boolean isEnter;
    private boolean isEr;
    private LocalDateTime createdAt;

    private HospDxDto hospDXDto;
}

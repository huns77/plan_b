package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPTDto {
    private int id;
    private int stdId;
    private int docId;
    private boolean isEnter;
    private boolean isEr;
    private String comment;
    private LocalDateTime createdAt;
}

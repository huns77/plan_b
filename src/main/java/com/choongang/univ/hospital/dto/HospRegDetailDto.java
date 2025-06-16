package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospRegDetailDto {
    private int id;
    private int stdId;
    private int docId;
    private String comment;
    private LocalDateTime createdAt;

    private HospPtDto hospPtDto;
    private HospDocDto hospDocDto;
}

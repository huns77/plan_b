package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospDXDisDto {
    private int id;
    private int disId;
    private int dxId;
    private LocalDateTime createdAt;
}

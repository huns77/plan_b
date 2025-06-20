package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospRxDto {
    private int id;
    private int dxId;
    private String comment;
    private int expiry;
    private boolean isPrint;
    private LocalDateTime createdAt;
}

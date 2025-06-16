package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospMedicineDto {
    private int id;
    private int med3Id;
    private String name;
    private LocalDateTime createdAt;
}

package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospRxMeDetailDto {
    private int id;
    private int rxId;
    private int medId;
    private int duration;
    private int frequency;
    private int count;
    private String caution;
    private LocalDateTime createdAt;

    private HospMedicineDto hospMedicineDto;
}

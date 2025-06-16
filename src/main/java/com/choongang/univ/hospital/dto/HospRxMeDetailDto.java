package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospRxMeDetailDto {
    private int id;
    private int rxId;
    private int medId;
    private int dateCount;
    private int frequency;
    private String caution;
    private LocalDateTime createdAt;

    private HospMedicineDto hospMedicineDto;
}

package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospDxDisDetailDto {
    private int id;
    private int dxId;
    private int disId;
    private LocalDateTime createdAt;

    private HospDiseaseDto hospDiseaseDto;
}

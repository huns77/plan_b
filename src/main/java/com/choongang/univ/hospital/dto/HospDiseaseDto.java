package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospDiseaseDto {
    private int id;
    private int dis3Id;
    private String name;
    private LocalDateTime createdAt;
}

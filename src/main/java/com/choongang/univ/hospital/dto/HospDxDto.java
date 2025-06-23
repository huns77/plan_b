package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospDxDto {
    private int id;
    private int ptId;
    private String symptom;
    private String history;
    private String medication;
    private String temp;
    private String exam;
    private String treatEx;
    private String judge;
    private String dx;
    private String followPlan;
    private String guide;
    private String comment;
    private LocalDateTime createdAt;
}

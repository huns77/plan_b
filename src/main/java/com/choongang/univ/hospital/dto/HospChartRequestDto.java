package com.choongang.univ.hospital.dto;


import lombok.Data;

import java.util.List;

@Data
public class HospChartRequestDto {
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
    private List<HospDiseaseDto> hospDiseaseDtoList;
    private List<HospRxMeRequestDto> hospRxMeRequestDtoList;
}

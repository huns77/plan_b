package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HospDxDetailDto {
    private int id;
    private int ptId;
    private String symptom;
    private String history;
    private String medication;
    private String temp;
    private String exam;
    private String judge;
    private String dx;
    private String followPlan;
    private String guide;
    private String comment;
    private LocalDateTime createdAt;

    private List<HospDxDisDetailDto> hospDxDisDetailDtoList;
    private List<HospDxImgDto> hospDxImgDtoList;
    private HospRxDetailDto hospRxDetailDto;
    private HospReceiptDetailDto hospReceiptDetailDto;
}

package com.choongang.univ.hospital.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospPtRequestDto {
    private int id;

    // JSON 필드명이 "isEnter"일 때 매핑
    @JsonProperty("isEnter")
    private boolean isEnter;

    // JSON 필드명이 "isEr"일 때 매핑
    @JsonProperty("isEr")
    private boolean isEr;

    // JSON 필드명이 "isCancel"일 때 매핑
    @JsonProperty("isCancel")
    private boolean isCancel;

    private int docId;
    private int stdId;
    private double temp;
    private String comment;

    private LocalDateTime createdAt;
}

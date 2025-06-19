package com.choongang.univ.hospital.dto;

import lombok.Data;

@Data
public class HospRegRequestDto {
    private String studentNo;
    private int docId;
    private String comment;
    private String name;
    private double temp;
    private boolean isEr;
}

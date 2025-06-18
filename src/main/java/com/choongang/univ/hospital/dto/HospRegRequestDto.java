package com.choongang.univ.hospital.dto;

import lombok.Data;

@Data
public class HospRegRequestDto {
    private int stdId;
    private int docId;
    private String comment;
    private String name;
    private int isEr;
}

package com.choongang.univ.hospital.dto;

import lombok.Data;

@Data
public class HospResRequestDto {
    private int stdId;
    private String date;      // "YYYY-MM-DD"
    private String time;      // "HH:mm"
    private boolean enter;
    private String symptom;
}

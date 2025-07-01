package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospResDetailDto {
    private int id;
    private int stdId;
    private int timeId;
    private boolean enter;
    private String comment;
    private LocalDateTime createdAt;

    private HospResTimeDetailDto hospResTimeDetailDto;
}

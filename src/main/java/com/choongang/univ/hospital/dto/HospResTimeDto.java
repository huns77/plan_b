package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class HospResTimeDto {
    private int id;
    private int docId;
    private LocalDate date;
    private LocalTime time;
    private LocalDateTime createdAt;
}

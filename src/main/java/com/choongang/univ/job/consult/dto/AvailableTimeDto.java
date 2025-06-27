package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AvailableTimeDto {
    private int id;
    private String availableTimes;
    private LocalDateTime createdAt;
}

package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobClickDate {
    private int id;
    private LocalDate clickdate;
    private LocalDateTime createdAt;
}

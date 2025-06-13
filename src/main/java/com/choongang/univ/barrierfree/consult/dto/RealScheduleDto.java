package com.choongang.univ.barrierfree.consult.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class RealScheduleDto {
    private int id;
    private int counselorId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
}

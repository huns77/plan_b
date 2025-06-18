package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BfRegisterWeekScheduleDto {
    private int id;
    private int semesterId;
    private int weekNum;
    private LocalDate startDate;
    private LocalDate endDate;
}

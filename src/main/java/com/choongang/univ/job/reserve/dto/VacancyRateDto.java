package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class VacancyRateDto {
    private String date;
    private int reservedCount;
    private double vacancyRate; // 걍 하루에 최대 6번 예약한다고 생각하고 만들었음
}

package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class WeeklyVacancyRateDto {
    private String date;          // 예: "2025-07-01"
    private int reservedCount;    // 해당 날짜의 예약 수
    private double vacancyRate;    // 주간 공실률
}

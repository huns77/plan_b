package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class WeeklyVacancyRateDto {
    private String weekStartDate;   // 예: "2025-06-24" (해당 주의 시작일)
    private int reservedCount;      // 주간 총 예약 건수
    private double vacancyRate;     // 주간 공실률
}

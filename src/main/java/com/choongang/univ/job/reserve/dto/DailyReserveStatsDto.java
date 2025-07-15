package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class DailyReserveStatsDto {
    private String date;
    private int totalAmount;
    private double changeRate;
    private int reserveCount;
    private int avgAmount;
}

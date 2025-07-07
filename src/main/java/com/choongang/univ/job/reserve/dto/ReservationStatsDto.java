package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class ReservationStatsDto {
    private String date;
    private int reserveCount;
    private int totalAmount;
}

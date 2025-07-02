package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class DailyAmountDto {

    private LocalDate date;
    private int amount;

}

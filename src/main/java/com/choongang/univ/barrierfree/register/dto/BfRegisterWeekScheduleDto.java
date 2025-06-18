package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import lombok.Data;

@Data
public class BfRegisterWeekScheduleDto {
    private int id;
    private int semesterId;
    private int weekNum;
    private LocalDate startDate;
    private LocalDate endDate;

    // 주차 계산 메서드
    public void calculateWeekNum(LocalDate semesterStartDate) {
        long daysBetween = ChronoUnit.DAYS.between(semesterStartDate, this.startDate);
        this.weekNum = daysBetween < 0 ? 1 : (int)(daysBetween / 7) + 1;
    }
}

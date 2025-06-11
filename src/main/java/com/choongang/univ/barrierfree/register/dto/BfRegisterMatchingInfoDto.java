package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalTime;

import lombok.Data;

@Data
public class BfRegisterMatchingInfoDto {
    private int id;
    private int matchingId;
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
}

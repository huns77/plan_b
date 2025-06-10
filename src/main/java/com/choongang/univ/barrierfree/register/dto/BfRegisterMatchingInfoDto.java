package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalTime;

import lombok.Data;

@Data
public class BfRegisterMatchingInfoDto {
    public int id;
    public int matchingId;
    public String day_of_week;
    public LocalTime startTime;
    public LocalTime endTime;
}

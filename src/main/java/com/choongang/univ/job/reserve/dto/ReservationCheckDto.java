package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class ReservationCheckDto {
    private int studentId;  
    private int roomId;
    private String date;
}

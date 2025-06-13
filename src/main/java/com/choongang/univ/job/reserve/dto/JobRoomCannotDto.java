package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class JobRoomCannotDto {
    private int id;
    private int roomId;
    private LocalDate startDate;
    private LocalDate endDate;
    private int adminId;
    private String status;
}

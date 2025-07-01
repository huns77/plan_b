package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobPaySelectDto {

    private int id;
    private int studentId;
    private int roomId;
    private int qty;
    private int totalAmount;    
    private int facilityFee;
    private LocalDate reserveDate;
    private String reserveTimes; 
    private String status;
    private LocalDateTime createdAt;
    private String tid;
}

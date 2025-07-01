package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class JobLectureReserveDto {
    private int id;
    private int roomId;
    private int studentId;
    private LocalDate reserveDate;
    private LocalTime reserveTime;
    private int humanCount;
    private LocalDateTime cancelRequestDate;
    private LocalDateTime cancelDate;
    private LocalDateTime refundDate;
    private String isCancel;
    private String tid; // 결제 트랜잭션 id 
    private LocalDateTime registerDate;

}

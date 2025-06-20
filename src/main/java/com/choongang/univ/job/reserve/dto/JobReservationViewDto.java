package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class JobReservationViewDto {
// 기존 JobLectureReserveDto 대신

    private int id;
    private String studentName;
    private int studentId;
    private String roomName;
    private int roomId;
    private String buildingName;
    private int buildingId;
    private String collegeName;
    private int collegeId;
    private LocalDate reserveDate;
    private LocalTime reserveTime;
    private String isCancel;
    private LocalDateTime cancelDate;    

}

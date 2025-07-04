package com.choongang.univ.job.reserve.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class JobReservationViewDto {
// 기존 JobLectureReserveDto 대신

    private int id;
    private String studentName;
    private int studentId;
    private String roomName;
    private int roomId;
    private String imgLink;
    private String buildingName;
    private int buildingId;
    private String collegeName;
    private int collegeId;
    private int capacity;
    private String tid;
    private LocalDate reserveDate;
    private LocalTime reserveTime;
    private LocalDateTime refundDate;
    private LocalDateTime registerDate;
    private String isCancel;
    private int humanCount;
    private int facilityFee;
    private LocalDateTime cancelRequestDate;
    private LocalDateTime cancelDate;    
    private int major;
    private String studentNo; // 학번
    private LocalDate birth;
    private String email;
    private String phone;
    private String idPhotoLoc;
    private MultipartFile idPhotoFile;  
    private int entranceYear;
    private String status;
    private int grade;      
}

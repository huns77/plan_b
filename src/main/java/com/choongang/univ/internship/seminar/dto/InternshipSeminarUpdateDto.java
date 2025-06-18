package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarUpdateDto {
    private int id;
    private int seminarTempId;
    private String memo;
    private String rejectReason; //반려사유
    private String status; // 대기, 반려, 승인완료
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
}

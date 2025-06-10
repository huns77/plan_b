package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeAttendenceDto {
    private Integer id;
    private Integer enrollmentId;
    private Integer sessionNo;
    private String status;
    private LocalDateTime createdAt;
}

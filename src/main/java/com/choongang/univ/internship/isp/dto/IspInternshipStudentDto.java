package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspInternshipStudentDto {
    private int id;
    private int internshipId;
    private int studentId;
    private LocalDateTime createdAt;
}

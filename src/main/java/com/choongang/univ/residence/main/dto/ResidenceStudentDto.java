package com.choongang.univ.residence.main.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceStudentDto {
    private int id;
    private int studentId;
    private int roomAssignmentId;
    private LocalDateTime createdAt;
}
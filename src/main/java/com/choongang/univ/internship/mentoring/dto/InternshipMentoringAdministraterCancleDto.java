package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringAdministraterCancleDto {
    private int id;
    private int administraterId;
    private int studentCancleId;
    private String administraterCancleReason;
    private LocalDateTime createdAt;
}

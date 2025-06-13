package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringStudentCancleDto {
    private int id;
    private int mentoringMatchingId;
    private String studentCancleReason;
    private LocalDateTime createdAt;
}

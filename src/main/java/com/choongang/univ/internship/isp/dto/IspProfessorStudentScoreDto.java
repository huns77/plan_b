package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspProfessorStudentScoreDto {
    private int id;
    private int internshipStudentId;
    private int professorId;
    private String grade;
    private LocalDateTime createdAt;
}

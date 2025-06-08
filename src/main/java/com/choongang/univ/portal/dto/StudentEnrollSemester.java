package com.choongang.univ.portal.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StudentEnrollSemester {
    private int id;
    private int semesterId;
    private int studentId;
    private int credit;
    private double gpa;
    private LocalDateTime createdAt;
}

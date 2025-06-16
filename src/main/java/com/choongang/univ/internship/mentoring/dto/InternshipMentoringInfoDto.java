package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringInfoDto {
    private int id;
    private int studentId;
    private String selfIntroduce;
    private String preferDay;
    private String skills;
    private LocalDateTime createdAt; 
}

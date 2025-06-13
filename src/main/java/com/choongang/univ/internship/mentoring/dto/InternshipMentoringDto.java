package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class InternshipMentoringDto {
    private int id;
    private int mentoringInfoId;
    private String title;
    private String content;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String learningGoal;
    private String deleteStatus;
    private String writerType;
}

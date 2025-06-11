package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringMatching {
    private int id;
    private int mentoringId;
    private int mentoringInfoId;
    private String matchingStatus;
    private LocalDateTime createdAt;
}

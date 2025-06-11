package com.choongang.univ.internship.mentoring.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipMentoringDeleteArticle {
    private int id;
    private int mentoringId;
    private int administraterId;
    private String deleteReason;
    private LocalDateTime createdAt;
}

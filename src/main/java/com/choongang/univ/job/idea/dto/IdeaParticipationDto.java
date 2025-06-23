package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IdeaParticipationDto {
    private int id;
    private int ideaId;
    private int studentId;
    private String status;
    private LocalDateTime appledAt;
}

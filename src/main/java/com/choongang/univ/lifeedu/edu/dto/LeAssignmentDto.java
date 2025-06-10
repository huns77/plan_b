package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeAssignmentDto {
    private Integer id;
    private Integer lectureSectionId;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer score;
    private String fileAddress;
    private LocalDateTime createdAt;
}

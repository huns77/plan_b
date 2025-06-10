package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeEnrollmentDto {
    private Integer id;
    private Integer studentId;
    private Integer lectureSectionId;
    private boolean isPassed;
    private boolean active;
    private LocalDateTime createdAt;
}

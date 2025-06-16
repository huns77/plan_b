package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLectureSectionDto {
    private Integer id;
    private Integer lectureId;
    private String classification;
    private Integer maxEnrollment;
    private Integer totalSession;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime createdAt;
}

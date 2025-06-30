package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class InternshipDashboardResponseDto {
    private Integer count;
    private String categoryName;
    private String status;
    private String title;
    private LocalDate recruitStartDate;
    private LocalDate recruitEndDate;
    private String exRelationName;
}

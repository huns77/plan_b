package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class InternshipDashboardDto {
    LocalDate startMonth;
    LocalDate endMonth;
    String categoryName;
    String keyword;
    String keywordType;
}

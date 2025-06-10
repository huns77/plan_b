package com.choongang.univ.portal.dto;

import lombok.Data;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SemesterDto {
    private int id;
    private int year;
    private int semester;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime createdAt;
}

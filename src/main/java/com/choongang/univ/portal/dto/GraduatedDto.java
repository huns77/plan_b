package com.choongang.univ.portal.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GraduatedDto {
    private int id;
    private int studentId;
    private LocalDate date;
    private LocalDateTime createdAt;
}

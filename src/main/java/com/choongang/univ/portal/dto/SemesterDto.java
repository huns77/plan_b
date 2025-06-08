package com.choongang.univ.portal.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SemesterDto {
    private int id;
    private int year;
    private int semester;
    private LocalDateTime createdAt;
}

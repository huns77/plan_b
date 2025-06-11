package com.choongang.univ.internship.group.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PracticeCategoryDto {
    
    private int id;
    private String practiceCategoryType;
    private LocalDate createdAt;
}

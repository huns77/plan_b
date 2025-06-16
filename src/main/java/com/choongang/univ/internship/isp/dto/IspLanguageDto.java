package com.choongang.univ.internship.isp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspLanguageDto {
    private int id;
    private int studentApplicationId;
    private String languageName;
    private String examName;
    private String score;
    private LocalDate langPassDate;
    private LocalDateTime createdAt;
}

package com.choongang.univ.residence.convenience.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceConvenienceCategoryDto {
    private int id;
    private String name;
    private LocalDateTime createdAt;
}

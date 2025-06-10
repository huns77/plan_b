package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselCategoryDto {
    private int id;
    private String name;
    private LocalDateTime createAt;

}

package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselTargetCategoryDto {
    private int id;
	private String name;
	private LocalDateTime createdAt;
}

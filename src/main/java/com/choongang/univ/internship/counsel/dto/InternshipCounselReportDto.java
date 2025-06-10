package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselReportDto {
    private int id;
	private int reportCategoryId;
	private int administratorId;
	private String title;
	private String content;
	private LocalDateTime createdAt;
}

package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselReportDto {
    private int id;
	private String type;
	private int administratorId;
	private String title;
	private String content;
	private String isFixed;
	private LocalDateTime createdAt;
	private String isDeleted;
}

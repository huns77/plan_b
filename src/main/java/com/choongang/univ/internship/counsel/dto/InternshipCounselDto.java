package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselDto {
    private int id;
	private int studentId;
	private String counselCategory;
	private int counselTimeId;
	private String content;
	private String process;
	private LocalDateTime createdAt;
	
}

package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselResultDto {
    private int id	;
	private int counselId;
	private String content;
	private LocalDateTime createdAt;
}

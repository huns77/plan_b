package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselChangeReasonDto {
    private int id;
	private int counselId;
	private String type ;
	private String content;
	private LocalDateTime createdAt;
	private String reason;
}

package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselReviewDto {
    private int id;
	private int counselId;
	private String review;
	private int score;
	private LocalDateTime createdAt;
}

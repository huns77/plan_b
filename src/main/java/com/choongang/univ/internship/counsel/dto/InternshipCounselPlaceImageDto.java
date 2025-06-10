package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselPlaceImageDto {
	private int id;
	private int counselPlaceId;
	private String imageLink;
	private LocalDateTime createdAt;
}

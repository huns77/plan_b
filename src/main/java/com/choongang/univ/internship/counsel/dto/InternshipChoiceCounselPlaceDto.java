package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipChoiceCounselPlaceDto {
    private int id;
    private int counselId;
	private int counselPlaceId;
	private LocalDateTime createdAt;
}

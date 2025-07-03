package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipCounselPlaceDto {
    private int id;
	private int administratorId;
	private String name;
	private String address;
	private String imageLink;
	private LocalDateTime createdAt;
	private String isDeleted;

}

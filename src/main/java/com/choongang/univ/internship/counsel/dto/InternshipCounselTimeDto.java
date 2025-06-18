package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class InternshipCounselTimeDto {
    private int id;
	private int counselScheduleId;
	private LocalDate counselDate;
    private LocalTime counselTime;
	private LocalDateTime createdAt;
	private int administratorId;
}

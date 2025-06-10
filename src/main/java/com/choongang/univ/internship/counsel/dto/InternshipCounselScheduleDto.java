package com.choongang.univ.internship.counsel.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class InternshipCounselScheduleDto {
    private int id;
	private int administratorId;
	private LocalDate startDay;
	private LocalDate endDay;
	private LocalTime startTime;
	private LocalTime endTime;
	private String recurrenceDay;
	private LocalTime recurrenceTime;
	private LocalDateTime createdAt;
}

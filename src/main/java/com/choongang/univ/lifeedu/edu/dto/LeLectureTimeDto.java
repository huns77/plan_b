package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;

@Data
public class LeLectureTimeDto {
    private Integer id;
    private Integer lectureSectionId;
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private String classroomId;
    private LocalDateTime createdAt;
}

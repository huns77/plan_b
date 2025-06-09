package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLectureDto {
    private Integer id;
    private Integer lecturerId;
    private String title;
    private Integer tuitionFee;
    private Integer examRatio;
    private Integer assignmentRatio;
    private Integer attendenceRatio;
    private String syllabusAddress;
    private LocalDateTime createdAt;
}

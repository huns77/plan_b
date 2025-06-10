package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeGradeAppealDto {
    private Integer id;
    private Integer enrollmentId;
    private String status;
    private String content;
    private LocalDateTime createdAt;
}

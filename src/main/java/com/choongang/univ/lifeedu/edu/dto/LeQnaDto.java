package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeQnaDto {
    private Integer id;
    private Integer enrollmentId;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}

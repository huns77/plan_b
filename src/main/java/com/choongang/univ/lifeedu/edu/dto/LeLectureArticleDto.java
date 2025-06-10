package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLectureArticleDto {
    private Integer id;
    private Integer lectureSectionId;
    private String type;
    private String title;
    private String content;
    private String materialAddress;
    private LocalDateTime createdAt;
}

package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingDto {
    private int id;
    private int studentId;
    private String thumbnailUrl;
    // 설명 이미지 URL (옵션)
    private String descImageUrl;
    private String category;       // CURRICULUM, WELFARE, etc
    private String title;
    private String status;         // SUBMITTED, APPROVED, etc
    private int goalCount;
    private LocalDate openDate;
    private LocalDate closeDate;
    private String content;
    private String reward;
    private LocalDateTime createdAt;
}
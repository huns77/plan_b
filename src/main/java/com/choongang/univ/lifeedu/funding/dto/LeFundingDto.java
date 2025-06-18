package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class LeFundingDto {
    private int id;
    private int studentId;
    private String thumbnailUrl;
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
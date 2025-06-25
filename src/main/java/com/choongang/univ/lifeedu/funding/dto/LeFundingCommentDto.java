package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingCommentDto {
    private int id;
    private int fundingId;
    private int studentId;
    private String content;
    private LocalDateTime createdAt;
    private String studentName;
    private String title;
}

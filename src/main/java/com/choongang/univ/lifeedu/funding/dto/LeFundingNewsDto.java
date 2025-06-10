package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingNewsDto {
    private int id;
    private int fundingId;
    private String title;
    private String content;
    private String imageName;
    private String imageUrl;
    private LocalDateTime createdAt;
}

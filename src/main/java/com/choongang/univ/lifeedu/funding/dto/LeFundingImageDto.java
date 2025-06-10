package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingImageDto {
    private int id;
    private int fundingId;
    private String imageName;
    private String imageUrl;
    private LocalDateTime uploadedAt;
}

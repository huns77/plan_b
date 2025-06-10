package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRentalReviewDto {
    private int reviewId;
    private int rentalId;
    private int rate;
    private String content;
    private String isPublic; // 'Y' / 'N' 문자열로 쓰는 거라면 유지
    private LocalDateTime createdAt;
}

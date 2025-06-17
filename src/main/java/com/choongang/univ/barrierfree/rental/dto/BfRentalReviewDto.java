package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRentalReviewDto {
    private int reviewId;
    private int rentalId;
    private int rate;
    private String content;
    private String isPublic; //
    private LocalDateTime createdAt;
}

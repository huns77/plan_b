package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BfRentalMyRentalHistoryDto {
    private int rentalId; 
    private int equipmentId;
    private String disabledName;
    private String categoryName;
    private String status;
    private boolean isOverdue;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean hasReview;
    private String reviewContent;
    private LocalDate returnedAt;

}

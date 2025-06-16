package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BfRentalMyPenaltyHistoryDto {
    private String categoryName;
    private String reason;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate returnedAt;
}

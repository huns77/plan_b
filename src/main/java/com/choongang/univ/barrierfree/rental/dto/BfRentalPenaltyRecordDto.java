package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BfRentalPenaltyRecordDto {

    private int penaltyId;
    private int rentalId;
    private int categoryId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
}

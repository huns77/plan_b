package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRentalRentalRecordDto {
    private int rentalId;
    private int disabilityStudentId;
    private int equipmentId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime returnedAt;
}

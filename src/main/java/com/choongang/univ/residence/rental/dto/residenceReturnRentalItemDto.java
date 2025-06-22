package com.choongang.univ.residence.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class residenceReturnRentalItemDto {
    private int id;
    private int applyId;
    private LocalDateTime createdAt;
}

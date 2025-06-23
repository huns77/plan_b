package com.choongang.univ.residence.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class residenceLostItemDTO {
    private int id;
    private int rentalId;
    private LocalDateTime createdAt;
}
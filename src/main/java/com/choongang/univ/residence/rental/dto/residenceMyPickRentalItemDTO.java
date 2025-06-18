package com.choongang.univ.residence.rental.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceMyPickRentalItemDTO {
    private int id;
    private int studentId;
    private int itemId;
    private LocalDateTime createdAt;
}
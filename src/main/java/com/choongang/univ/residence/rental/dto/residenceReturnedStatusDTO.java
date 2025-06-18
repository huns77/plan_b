package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceReturnedStatusDTO {
    private int id;
    private int rentalId;
    private LocalDateTime createdAt;
}
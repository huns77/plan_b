package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceReturnedStatusDTO {
    private int id;
    private int rental_id;
    private LocalDateTime created_at;
}
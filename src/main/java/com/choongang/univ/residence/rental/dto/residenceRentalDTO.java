package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceRentalDTO {
    private int id;
    private int rental_apply_id;
    private LocalDateTime created_at;
}

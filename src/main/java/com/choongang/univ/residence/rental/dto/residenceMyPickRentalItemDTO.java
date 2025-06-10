package com.choongang.univ.residence.rental.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceMyPickRentalItemDTO {
    private int id;
    private int student_id;
    private int item_id;
    private LocalDateTime created_at;
}
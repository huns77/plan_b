package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceRentalItemImageDTO {
    private int id;
    private int itemId;
    private String imgLink;
    private LocalDateTime createdAt;
}

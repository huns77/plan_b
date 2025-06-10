package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceRentalItemImageDTO {
    private String id;
    private int itemId;
    private String imgLink;
    private LocalDateTime createdAt;
}

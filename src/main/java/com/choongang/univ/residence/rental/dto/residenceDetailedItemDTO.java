package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceDetailedItemDTO {
    private int id;
    private int itemId;
    private String name;
    private LocalDateTime createdAt;
}
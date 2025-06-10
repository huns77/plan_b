package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class residenceRegisteredRentalItemDTO {
    private int id;
    private int administratorId;
    private int detailedCategoryId;
    private String name;
    private String userGuide;
    private int usageLimitHours;
    private int requiredPoint;
    private LocalDateTime createdAt;
}
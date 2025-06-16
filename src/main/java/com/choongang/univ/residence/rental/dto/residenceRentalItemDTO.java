package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class residenceRentalItemDTO {
    private int id;
    private int administratorId;
    private int detailedCategoryId;
    private String name;
    private String userGuide;
    private int usageLimitHours;
    private int requiredPoint;
    private String status;
    private LocalDateTime createdAt;
}
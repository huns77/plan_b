package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidencePaymentHistory {
    private Integer id;
    private Integer applicationId;
    private String paid;
    private LocalDateTime createdAt;
}
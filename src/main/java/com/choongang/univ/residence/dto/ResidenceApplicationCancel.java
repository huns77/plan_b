package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancel {
    private int id;
    private int applicationId;
    private String status;
    private String reason;
    private LocalDateTime createdAt;
}
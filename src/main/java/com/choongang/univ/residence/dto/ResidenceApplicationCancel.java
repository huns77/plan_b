package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancel {
    private Integer id;
    private Integer applicationId;
    private String status;
    private String reason;
    private LocalDateTime createdAt;
}
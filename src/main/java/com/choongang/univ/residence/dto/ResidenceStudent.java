package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceStudent {
    private Integer id;
    private Integer studentId;
    private Integer roomAssignmentId;
    private LocalDateTime createdAt;
}
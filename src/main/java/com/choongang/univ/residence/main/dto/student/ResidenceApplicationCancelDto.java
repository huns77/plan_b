package com.choongang.univ.residence.main.dto.student;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancelDto {
    private Integer id;
    private Integer applicationId;
    private String status;
    private String reason;
    private LocalDateTime createdAt;
}
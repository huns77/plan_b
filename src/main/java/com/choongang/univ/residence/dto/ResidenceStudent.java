package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceStudent {
    private int id;
    private int studentId;
    private int roomAssignmentId;
    private LocalDateTime createdAt;
}
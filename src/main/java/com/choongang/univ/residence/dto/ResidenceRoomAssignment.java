package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoomAssignment {
    private Integer id;
    private Integer roomId;
    private Integer applicationId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
}
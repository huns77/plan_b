package com.choongang.univ.residence.main.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoomAssignment {
    private int id;
    private int roomId;
    private int applicationId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
}
package com.choongang.univ.residence.main.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationRoom {
    private int id;
    private int roomTypeId;
    private int applicationScheduleId;
    private int capacity;
    private String gender;
    private int fee;
}
package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoomType {
    private int id;
    private int capacity;
    private String gender;
    private String roomSize;
    private String roomContent;
}
package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceRoomTypeImage {
    private Integer id;
    private Integer roomTypeId;
    private String imageLoc;
    private LocalDateTime createdAt;
}
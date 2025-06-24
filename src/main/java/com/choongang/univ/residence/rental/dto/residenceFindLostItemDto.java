package com.choongang.univ.residence.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class residenceFindLostItemDto {
    private int id;
    private int lostId;
    private LocalDateTime createdAt;
}

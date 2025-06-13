package com.choongang.univ.residence.convenience.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceConveniencePictureDto {
    private int id;
    private int convenienceId;
    private String link;
    private LocalDateTime createdAt;
}

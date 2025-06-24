package com.choongang.univ.residence.convenience.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceConvenienceDto {
    private int id;
    private int categoryId;
    private int administratorId;
    private String name;
    private String wayDescription;
    private String address;
    private double latitude;
    private double longitude;
    private String tel;
    private String operatingHour;
    private String thumbnail;
    private LocalDateTime createdAt;


}




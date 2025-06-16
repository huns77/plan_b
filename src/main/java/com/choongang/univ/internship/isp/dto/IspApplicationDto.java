package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspApplicationDto {
    private int id;
    private int recruitId;
    private int studentApplicationId;
    private String state;
    private LocalDateTime createdAt;
}

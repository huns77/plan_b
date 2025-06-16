package com.choongang.univ.internship.isp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspCertificationDto {
    private int id;
    private int studentApplicationId;
    private String organizationName;
    private String certificateName;
    private LocalDate certiPassDate;
    private LocalDateTime createdAt;
}

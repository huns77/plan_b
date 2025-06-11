package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipExRelationDto {
    private int id;
    private int exRelationId;
    private String exRelationName;
    private String ceoName;
    private String phone;
    private String email;
    private String address;
    private String businessType;
    private String businessSize;
    private int people;
    private String logoImage;
    private LocalDateTime createdAt;
}

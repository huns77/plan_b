package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeExRelationDto {
    private int id;
    private String accountName;
    private String password;
    private String center;
    private LocalDateTime createdAt;
}

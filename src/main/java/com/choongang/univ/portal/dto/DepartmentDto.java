package com.choongang.univ.portal.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DepartmentDto {
    private int id;
    private String name;
    private String phone;
    private LocalDateTime createdAt;
}

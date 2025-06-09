package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeStudentDto {
    private Integer id;
    private Integer relationId;
    private String name;
    private String gender;
    private String phone;
    private String address;
    private LocalDateTime birth;
    private String email;
    private LocalDateTime createdAt;
}

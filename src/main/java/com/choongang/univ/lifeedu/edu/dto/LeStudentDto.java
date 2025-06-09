package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeStudentDto {
    private int id;
    private int relationId;
    private String name;
    private String gender;
    private String phone;
    private String address;
    private LocalDateTime birth;
    private String email;
    private LocalDateTime createdAt;
}

package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HospDocDto {
    private int id;
    private String name;
    private String registrationNo;
    private String gender;
    private LocalDate birth;
    private String comment;
    private String specialty;
    private String phone;
    private String room;
    private LocalDateTime createdAt;
}

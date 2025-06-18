package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HospResWithStdDto {
    private int id;
    private int stdId;
    private int timeId;
    private String comment;
    private LocalDateTime createdAt;

    private String studentNo;
    private String name;
    private String registrationId;
    private LocalDate birth;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private String idPhotoLoc;
    private String status;
    private int grade;

    private HospResTimeDetailDto hospResTimeDetailDto;
}

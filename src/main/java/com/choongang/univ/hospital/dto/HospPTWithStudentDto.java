package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HospPTWithStudentDto {
    private int id;
    private int stdId;
    private int docId;
    private boolean isEnter;
    private boolean isEr;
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
}

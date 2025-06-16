package com.choongang.univ.hospital.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HospStdDetailDto {
    private int id;
    private int major;
    private int subMajor;
    private String studentNo;
    private String password;
    private String name;
    private String registrationId;
    private LocalDate birth;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private String idPhotoLoc;
    private MultipartFile idPhotoFile;
    private int entranceYear;
    private String status;
    private int grade;
    private String kakaoId;
    private String nickname;
    private LocalDateTime createdAt;

    private List<HospResDetailDto> hospResDetailDtoList;
    private List<HospRegDetailDto> hospRegDetailDtoList;
}

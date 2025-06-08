package com.choongang.univ.portal.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Data
public class AdministrationDto {
    private int id;
    private String administrationNo;
    private String password;
    private String name;
    private String registrationId;
    private String birth;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private MultipartFile idPhotoFile;
    private String idPhotoLoc;
    private String center;
    private LocalDateTime createdAt;
}
